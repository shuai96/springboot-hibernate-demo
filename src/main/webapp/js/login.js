document.addEventListener('DOMContentLoaded', function () {
    var form = document.querySelector('form');
    if (!form) return;
    form.addEventListener('submit', function (e) {
        var uEl = document.getElementById('username');
        var pEl = document.getElementById('password');
        var u = (uEl && uEl.value || '').trim();
        var p = (pEl && pEl.value || '').trim();
        if (!u || !p) {
            e.preventDefault();
            alert('请输入用户名和密码');
            if (uEl) uEl.focus();
        }
    });
});

