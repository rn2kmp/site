// Code block copy buttons and the home page code preview.
document.querySelectorAll('[data-copy]').forEach(function (button) {
    button.addEventListener('click', function () {
        var code = button.closest('figure').querySelector('code').innerText;
        navigator.clipboard.writeText(code).then(function () {
            button.textContent = 'Copied';
            setTimeout(function () { button.textContent = 'Copy'; }, 1600);
        });
    });
});

function setupHeroEditor(editor) {
    var examples = Array.from(editor.querySelectorAll('[data-hero-example]'));
    var playback = editor.querySelector('[data-hero-playback]');
    var reducedMotion = window.matchMedia('(prefers-reduced-motion: reduce)');
    var activeStep = 0;
    var playing = false;
    var timer;

    function selectStep(index) {
        activeStep = index;
        examples.forEach(function (example, exampleIndex) {
            example.hidden = exampleIndex !== activeStep;
        });
    }

    function setPlaying(next) {
        playing = next;
        window.clearInterval(timer);
        editor.classList.toggle('is-playing', playing);
        playback.setAttribute('aria-label', playing ? 'Pause code examples' : 'Play code examples');
        if (playing) {
            timer = window.setInterval(function () {
                selectStep((activeStep + 1) % examples.length);
            }, 4700);
        }
    }

    playback.addEventListener('click', function () {
        setPlaying(!playing);
    });
    reducedMotion.addEventListener('change', function (event) {
        if (event.matches) setPlaying(false);
    });

    playback.hidden = false;
    setPlaying(!reducedMotion.matches);
}

document.querySelectorAll('[data-hero-editor]').forEach(setupHeroEditor);
