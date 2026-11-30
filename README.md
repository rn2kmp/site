# rn2kmp.dev

Source of the [rn2kmp.dev](https://rn2kmp.dev) website: migration guide, docs, examples and articles for
[RN2KMP](https://github.com/rn2kmp/demo).

Kotlin 2.3 + Ktor 3.4 (Netty), Freemarker templates, Markdown content rendered at startup. No JS framework and no
external requests.

## Develop

```bash
./gradlew :app:run        # http://localhost:8080 (PORT env overrides)
./gradlew :app:test
```

## Content

Pages are Markdown files in `app/src/main/resources/content/`, registered in the `files` list of
`infrastructure/MarkdownPages.kt`. Front matter keys: `title`, `description`, `order`, `date`, `nav`, `template`.
Fenced code blocks are highlighted server-side (kotlin, kts, ts, tsx, js, json, bash).

## Docker

```bash
./gradlew :app:buildImage                 # local image "rn2kmp/site"
docker compose up                         # http://localhost:8080
DOCKER_HUB_PASSWORD=... ./gradlew publishImage   # publishes rn2kmp/site
```

The GitHub workflow runs the tests on every push and publishes the image from `main`. It needs the
`DOCKER_HUB_PASSWORD` repository secret.

## Deploy

The Helm chart is in `helm/rn2kmp`. It runs `rn2kmp/site` and exposes `rn2kmp.dev` and `www.rn2kmp.dev` through an
ingress, with the TLS secret `rn2kmp-tls`.

```bash
helm upgrade -i rn2kmp ./helm/rn2kmp            # add -n <namespace> to pick one
kubectl rollout restart deploy rn2kmp           # to pick up a new `latest` image
```
