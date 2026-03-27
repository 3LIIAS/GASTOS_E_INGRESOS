document.addEventListener('DOMContentLoaded', function() {
    const formRegistro = document.getElementById('form-registro');

    formRegistro.addEventListener('submit', function(evento) {

        evento.preventDefault();


        const formData = new FormData(formRegistro);
        const parametros = new URLSearchParams(formData);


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
                    alert("¡Registro exitoso!: " + texto);
                    window.location.href = '/login.html';
                });
            } else {
                return respuesta.text().then(textoError => {
                    alert("Error en el registro: " + textoError);
                });
            }
        })
        .catch(error => {
            console.error('Error de red:', error);
            alert("Ocurrió un error al conectar con el servidor.");
        });
    });
});