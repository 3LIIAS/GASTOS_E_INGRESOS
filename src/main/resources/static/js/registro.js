document.addEventListener('DOMContentLoaded', function() {
    const formRegistro = document.getElementById('form-registro');

    formRegistro.addEventListener('submit', function(evento) {
        evento.preventDefault();

        const formData = new FormData(formRegistro);
        const parametros = new URLSearchParams(formData);

        // Pantalla de carga mientras se crea el usuario
        Swal.fire({
            title: 'Creando cuenta...',
            text: 'Estamos configurando tu cartera digital',
            allowOutsideClick: false,
            didOpen: () => {
                Swal.showLoading();
            },
            background: '#1a1a1a',
            color: '#e0e0e0'
        });

        fetch('/api/auth/registro', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: parametros.toString()
        })
        .then(respuesta => {
            if (respuesta.ok) {
                return respuesta.text().then(texto => {
                    Swal.fire({
                        icon: 'success',
                        title: '¡Registro completado!',
                        text: 'Tu cuenta ha sido creada con éxito.',
                        background: '#1a1a1a',
                        color: '#e0e0e0',
                        confirmButtonColor: '#03dac6', // Turquesa de éxito
                        timer: 2500,
                        showConfirmButton: false
                    }).then(() => {
                        window.location.href = '/login.html';
                    });
                });
            } else {
                return respuesta.text().then(textoError => {
                    Swal.fire({
                        icon: 'error',
                        title: 'Error en el registro',
                        text: textoError || "No se pudo crear la cuenta",
                        background: '#1a1a1a',
                        color: '#e0e0e0',
                        confirmButtonColor: '#cf6679'
                    });
                });
            }
        })
        .catch(error => {
            console.error('Error de red:', error);
            Swal.fire({
                icon: 'error',
                title: 'Error de conexión',
                text: 'El servidor no responde. Revisa tu conexión.',
                background: '#1a1a1a',
                color: '#e0e0e0',
                confirmButtonColor: '#cf6679'
            });
        });
    });
});