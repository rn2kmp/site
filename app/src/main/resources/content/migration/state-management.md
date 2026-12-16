---
title: Manage state during migration
nav: State management
description: Move React Native screen state to a Kotlin ViewModel with StateFlow while Expo Router and the existing UI stay in React Native.
order: 7
---

## Keep one owner

If several routes share a React Native store, keep it in place until you can move its readers and writers together. A first Compose screen can receive that store’s state as props and report actions through callbacks. If the screen owns its own loading, data and retry behavior, you can move that state to Kotlin while keeping its React Native UI and navigation. RN2KMP 0.2.0 generates a React hook for a read-only `StateFlow` exported with `@ReactNativeFlow`.

## Expose the Pokédex ViewModel

The [Pokémon detail route](https://github.com/rn2kmp/demo-pokedex/blob/main/react-native-app/src/app/pokemon/%5Bid%5D.tsx) still gets the Pokémon ID from Expo Router. Kotlin owns the request, loading state, errors and retry. The [ViewModel](https://github.com/rn2kmp/demo-pokedex/blob/main/kotlin-multiplatform-app/shared/src/commonMain/kotlin/me/nathanfallet/pokedex/presentation/detail/PokemonDetailViewModel.kt) writes to a private `MutableStateFlow` and exposes its state read-only. The React Native implementation imports a small [presenter](https://github.com/rn2kmp/demo-pokedex/blob/main/kotlin-multiplatform-app/shared/src/commonMain/kotlin/me/nathanfallet/pokedex/bridge/ReactNativeViewModels.kt) that forwards that state and owns a `ViewModelStore` for the screen.

```kotlin
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import dev.rn2kmp.annotations.ReactNativeClass
import dev.rn2kmp.annotations.ReactNativeFlow
import dev.rn2kmp.annotations.ReactNativeFunction
import kotlinx.coroutines.flow.StateFlow
import me.nathanfallet.pokedex.di.PokedexGraph
import me.nathanfallet.pokedex.presentation.detail.PokemonDetailUiState
import me.nathanfallet.pokedex.presentation.detail.PokemonDetailViewModel

@ReactNativeClass
class PokemonDetailPresenter internal constructor(id: Int) {
    private val store = ViewModelStore()
    private val viewModel = ViewModelProvider.create(
        store,
        viewModelFactory { initializer { PokemonDetailViewModel(id, PokedexGraph.getPokemonDetail) } },
    )[PokemonDetailViewModel::class]

    @ReactNativeFlow(name = "pokemonDetailState")
    val state: StateFlow<PokemonDetailUiState> get() = viewModel.state

    @ReactNativeFunction
    fun retry() = viewModel.load()

    @ReactNativeFunction
    fun close() = store.clear()
}

@ReactNativeFunction
fun openPokemonDetail(id: Int): PokemonDetailPresenter = PokemonDetailPresenter(id)
```

The explicit export name generates `usePokemonDetailState(presenter)`. The first argument identifies the Kotlin instance, so two routes can observe separate ViewModels even when they display the same Pokémon. See the [annotation reference](/docs/annotations/#stateflow) for top-level properties and functions. After adding or changing the exports, [regenerate the bindings and rebuild the native app](/docs/installation/#generate-and-install-the-package).

## Acquire and release the handle

This detail-only adaptation of the [Pokédex React Native implementation](https://github.com/rn2kmp/demo-pokedex/blob/main/react-native-app/src/components/KotlinStateScreens.tsx) keeps the existing `PokemonDetailView`. Acquire the presenter in an effect after React commits the screen. Store the factory and handle together so a render for a new ID can show loading while its presenter is being acquired.

```tsx
import { useCallback, useEffect, useState } from "react";
import {
  openPokemonDetail,
  usePokemonDetailState,
  type PokemonDetailPresenter,
} from "react-native-shared";
import { PokemonDetailView } from "@/components/PokemonDetailRn";
import { Centered, Loading } from "@/components/Ui";

export function PokemonDetailKotlinState({ id }: { id: number }) {
  const open = useCallback(() => openPokemonDetail(id), [id]);
  const [presenter, setPresenter] = useState<{
    open: () => PokemonDetailPresenter;
    value: PokemonDetailPresenter;
  }>();

  useEffect(() => {
    const value = open();
    // eslint-disable-next-line react-hooks/set-state-in-effect
    setPresenter({ open, value });

    return () => {
      try {
        value.close();
      } finally {
        value.release();
      }
    };
  }, [open]);

  if (!presenter || presenter.open !== open) {
    return <Centered><Loading /></Centered>;
  }

  return <KotlinDetail presenter={presenter.value} />;
}

function KotlinDetail({ presenter }: { presenter: PokemonDetailPresenter }) {
  const state = usePokemonDetailState(presenter);

  return (
    <PokemonDetailView
      detail={state?.pokemon ?? null}
      error={state?.error ?? null}
      load={() => presenter.retry()}
    />
  );
}
```

- The hook starts observation while the consumer is mounted and cancels it on cleanup. It returns `undefined` until the first value arrives. Kotlin `null` arrives as JavaScript `null`.
- `close()` clears the demo’s route-owned `ViewModelStore` and cancels its ViewModel work. `release()` releases the exported object handle and cancels any remaining subscriptions associated with it. If a parent shares a presenter between routes, let that parent handle both operations.
- Calling `openPokemonDetail(id)` from `useMemo` acquires a handle during render. React can discard that render before effect cleanup is registered. Acquire the handle after commit so every acquisition has a matching cleanup, including during development remounts.

## Verify the handoff

In the [Pokédex demo](/examples/#migration-demo), choose **React Native** and **Kotlin (StateFlow)** for the list and detail. Open Bulbasaur, go back, then open Ivysaur and verify that each page shows the right Pokémon. Exercise loading, retries and reopening on Android and iOS. Check that the existing route and rollout switch still work in both modes. If the app persists state, include a real upgrade from an earlier build and follow the [storage migration guide](/ecosystem/storage/).
