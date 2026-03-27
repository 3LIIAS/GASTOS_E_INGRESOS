document.addEventListener('DOMContentLoaded', function() {
    const formLogin = document.getElementById('form-login');

    formLogin.addEventListener('submit', function(evento) {
        evento.preventDefault();

        const formData = new FormData(formLogin);
        const parametros = new URLSearchParams(formData);

        fetch('/api/auth/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: parametros.toString()
        })
        .then(respuesta => {
            if (respuesta.ok) {
                return respuesta.json().then(usuario => {

                    localStorage.setItem('usuarioId', usuario.id);
                    localStorage.setItem('usuarioRol', usuario.rol);
                    localStorage.setItem('usuarioEmail', usuario.email);

                    alert("Bienvenido " + usuario.email + " (" + usuario.rol + ")");
                    window.location.href = '/calendario.html';
                });
            } else {
                return respuesta.text().then(textoError => {
                    alert("Error: " + textoError);
                });
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert("Error de conexión con el servidor");
        });
    });
});