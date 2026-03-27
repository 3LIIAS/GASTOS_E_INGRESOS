document.addEventListener('DOMContentLoaded', function() {
    const ID_SESION = localStorage.getItem('usuarioId');
    const ROL_SESION = localStorage.getItem('usuarioRol');
    const EMAIL_SESION = localStorage.getItem('usuarioEmail');

    let idConsulta = ID_SESION;

    if (!ID_SESION) {
        window.location.href = '/login.html';
        return;
    }

    const Toast = Swal.mixin({
        toast: true,
        position: 'top-end',
        showConfirmButton: false,
        timer: 3000,
        timerProgressBar: true,
        background: '#1a1a1a',
        color: '#bb86fc'
    });

    document.getElementById('btn-logout').addEventListener('click', () => {
        localStorage.clear();
        window.location.href = '/login.html';
    });

    function gestionarAvisos() {
        if (ROL_SESION === 'SUPERADMIN') return;
        const lista = document.getElementById('lista-notificaciones');
        const seccion = document.getElementById('seccion-notificaciones');
        seccion.style.display = 'block';

        fetch(`/api/notificaciones/usuario/${ID_SESION}`)
            .then(res => res.ok ? res.json() : [])
            .then(data => {
                lista.innerHTML = '';
                if (data.length > 0) {
                    data.forEach(n => {
                        const li = document.createElement('li');
                        li.className = 'notificacion-item';
                        li.innerHTML = `<span><strong>AVISO:</strong> ${n.mensaje}</span>`;
                        lista.appendChild(li);
                    });
                } else {
                    lista.innerHTML = '<li class="notificacion-item"><span>No hay avisos nuevos. Todo al día.</span></li>';
                }
            })
            .catch(() => {
                lista.innerHTML = '<li class="notificacion-item">Sincronizando avisos...</li>';
            });
    }

    const btnLimpiar = document.getElementById('btn-limpiar-notif');
    if (btnLimpiar) {
        btnLimpiar.addEventListener('click', () => {
            fetch(`/api/notificaciones/usuario/${ID_SESION}/leer`, { method: 'POST' })
                .then(() => gestionarAvisos());
        });
    }

    function renderizarInterfaz() {
        fetch(`/api/transacciones/usuario/${idConsulta}`)
            .then(res => res.json())
            .then(data => {
                calendar.removeAllEvents();
                let balance = 0;

                const listaEventos = data.map(m => {
                    const cifra = parseFloat(m.importe) || 0;
                    balance += (m.categoria === 'INGRESO') ? cifra : -cifra;

                    return {
                        id: m.id,
                        title: `${m.descripcion}: ${cifra.toFixed(2)}€`,
                        start: m.fecha,
                        color: m.categoria === 'INGRESO' ? '#03dac6' : '#cf6679',
                        extendedProps: m
                    };
                });

                calendar.addEventSource(listaEventos);
                refrescarPanelSaldo(balance);
            })
            .catch(err => console.error(err));
    }

    function refrescarPanelSaldo(cantidad) {
        const visual = document.getElementById('saldo-actual');
        if (visual) {
            visual.textContent = cantidad.toFixed(2) + " €";
            visual.className = cantidad > 0 ? 'saldo-positivo' : (cantidad < 0 ? 'saldo-negativo' : 'saldo-cero');
        }
    }

    const calendar = new FullCalendar.Calendar(document.getElementById('calendar'), {
        initialView: 'dayGridMonth',
        locale: 'es',
        headerToolbar: { left: 'prev,next today', center: 'title', right: '' },
        dateClick: (info) => controlModalNueva(info.dateStr),
        eventClick: (info) => controlModalUpdate(info.event)
    });
    calendar.render();

    const elModal = document.getElementById('modal-movimiento');
    const elForm = document.getElementById('form-movimiento');

    function controlModalNueva(f) {
        elForm.reset();
        document.getElementById('movimiento-id').value = '';
        document.getElementById('movimiento-fecha').value = f;
        document.getElementById('fecha-seleccionada-texto').textContent = f;
        document.getElementById('btn-eliminar').style.display = 'none';
        elModal.className = 'modal-card';
        elModal.parentElement.classList.remove('modal-oculto');
    }

    function controlModalUpdate(ev) {
        const d = ev.extendedProps;
        document.getElementById('movimiento-id').value = ev.id;
        document.getElementById('movimiento-descripcion').value = d.descripcion;
        document.getElementById('movimiento-importe').value = d.importe;
        document.getElementById('movimiento-categoria').value = d.categoria;
        document.getElementById('movimiento-fecha').value = d.fecha;
        document.getElementById('fecha-seleccionada-texto').textContent = d.fecha;
        document.getElementById('btn-eliminar').style.display = 'block';
        elModal.parentElement.classList.remove('modal-oculto');
    }

    elForm.addEventListener('submit', (e) => {
        e.preventDefault();
        const idTrans = document.getElementById('movimiento-id').value;
        const fd = new URLSearchParams();
        fd.append('descripcion', document.getElementById('movimiento-descripcion').value);
        fd.append('importe', document.getElementById('movimiento-importe').value);
        fd.append('categoria', document.getElementById('movimiento-categoria').value);
        fd.append('fecha', document.getElementById('movimiento-fecha').value);
        fd.append('usuarioId', idConsulta);

        fetch(idTrans ? `/api/transacciones/${idTrans}` : '/api/transacciones', {
            method: idTrans ? 'PUT' : 'POST',
            body: fd
        }).then(res => {
            if (res.ok) {
                elModal.parentElement.classList.add('modal-oculto');
                renderizarInterfaz();
                Toast.fire({ icon: 'success', title: 'Registro actualizado' });
            } else {
                Swal.fire({ icon: 'error', title: 'Ups...', text: 'No se pudo guardar.', background: '#1a1a1a', color: '#fff' });
            }
        });
    });

    document.getElementById('btn-cancelar').addEventListener('click', () => elModal.parentElement.classList.add('modal-oculto'));

    document.getElementById('btn-eliminar').addEventListener('click', () => {
        const idEliminar = document.getElementById('movimiento-id').value;
        Swal.fire({
            title: '¿Borrar registro?',
            icon: 'warning',
            showCancelButton: true,
            confirmButtonColor: '#cf6679',
            confirmButtonText: 'Sí, eliminar',
            background: '#1a1a1a', color: '#fff'
        }).then((result) => {
            if (result.isConfirmed) {
                fetch(`/api/transacciones/${idEliminar}`, { method: 'DELETE' })
                    .then(res => {
                        if (res.ok) {
                            elModal.parentElement.classList.add('modal-oculto');
                            renderizarInterfaz();
                            Toast.fire({ icon: 'success', title: 'Eliminado correctamente' });
                        }
                    });
            }
        });
    });

    document.getElementById('form-transferencia').addEventListener('submit', (e) => {
        e.preventDefault();
        const combo = document.getElementById('trans-receptor');
        const valImporte = document.getElementById('trans-importe').value;

        Swal.fire({
            title: '¿Confirmar transferencia?',
            text: `Enviarás ${valImporte}€ a ${combo.options[combo.selectedIndex].text}`,
            icon: 'info',
            showCancelButton: true,
            confirmButtonColor: '#bb86fc',
            confirmButtonText: 'Confirmar envío',
            background: '#1a1a1a', color: '#fff'
        }).then((result) => {
            if (result.isConfirmed) {
                const dat = new URLSearchParams();
                dat.append('emisorId', ID_SESION);
                dat.append('receptorId', combo.value);
                dat.append('importe', valImporte);
                dat.append('concepto', "Transferencia de " + EMAIL_SESION);

                fetch('/api/transacciones/transferencia', { method: 'POST', body: dat })
                    .then(res => {
                        if(res.ok) {
                            Swal.fire({ icon: 'success', title: '¡Enviado!', background: '#1a1a1a', color: '#fff' });
                            renderizarInterfaz();
                            e.target.reset();
                        } else {
                            Swal.fire({ icon: 'error', title: 'Error', text: 'Saldo insuficiente.', background: '#1a1a1a', color: '#fff' });
                        }
                    });
            }
        });
    });

    function obtenerCuentas() {
        fetch('/api/auth/usuarios')
            .then(res => res.json())
            .then(users => {
                const selTrans = document.getElementById('trans-receptor');
                const selAdmin = document.getElementById('selector-usuarios');
                if(selTrans) selTrans.innerHTML = '<option value="">Elegir destinatario...</option>';
                users.forEach(u => {
                    if (u.id != ID_SESION) {
                        if(selTrans) {
                            let o = document.createElement('option');
                            o.value = u.id; o.textContent = u.email;
                            selTrans.appendChild(o);
                        }
                        if (ROL_SESION === 'SUPERADMIN' && selAdmin) {
                            let o = document.createElement('option');
                            o.value = u.id; o.textContent = u.email;
                            selAdmin.appendChild(o);
                        }
                    }
                });
            });
    }

    if (ROL_SESION === 'SUPERADMIN') {
        const comboAdmin = document.getElementById('selector-usuarios');
        document.getElementById('panel-superadmin').style.display = 'block';
        comboAdmin.addEventListener('change', (e) => {
            idConsulta = e.target.value || ID_SESION;
            renderizarInterfaz();
        });
    }

    renderizarInterfaz();
    obtenerCuentas();
    gestionarAvisos();
});