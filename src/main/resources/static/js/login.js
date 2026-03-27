document.addEventListener('DOMContentLoaded', function() {
    const formLogin = document.getElementById('form-login');

    formLogin.addEventListener('submit', function(evento) {
        evento.preventDefault();

        const formData = new FormData(formLogin);
        const parametros = new URLSearchParams(formData);

        // Mostrar indicador de carga
        Swal.fire({
            title: 'Autenticando...',
            allowOutsideClick: false,
            didOpen: () => {
                Swal.showLoading();
            },
            background: '#1a1a1a',
            color: '#e0e0e0'
        });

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

                    Swal.fire({
                        icon: 'success',
                        title: '¡Bienvenido!',
                        text: `${usuario.email} (${usuario.rol})`,
                        background: '#1a1a1a',
                        color: '#e0e0e0',
                        confirmButtonColor: '#bb86fc',
                        timer: 2000,
                        showConfirmButton: false
                    }).then(() => {
                        window.location.href = '/calendario.html';
                    });
                });
            } else {
                return respuesta.text().then(textoError => {
                    Swal.fire({
                        icon: 'error',
                        title: 'Fallo al entrar',
                        text: textoError || "Credenciales incorrectas",
                        background: '#1a1a1a',
                        color: '#e0e0e0',
                        confirmButtonColor: '#cf6679'
                    });
                });
            }
        })
        .catch(error => {
            console.error('Error:', error);
            Swal.fire({
                icon: 'error',
                title: 'Error de red',
                text: 'No se pudo conectar con el servidor',
                background: '#1a1a1a',
                color: '#e0e0e0',
                confirmButtonColor: '#cf6679'
            });
        });
    });
});