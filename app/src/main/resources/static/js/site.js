// The only script of the website: it adds a "Copy" button to the code blocks. Everything works without it.
document.querySelectorAll('[data-copy]').forEach(function (button) {
    button.addEventListener('click', function () {
        var code = button.closest('figure').querySelector('code').innerText;
        navigator.clipboard.writeText(code).then(function () {
            button.textContent = 'Copied';
            setTimeout(function () { button.textContent = 'Copy'; }, 1600);
        });
    });
});
