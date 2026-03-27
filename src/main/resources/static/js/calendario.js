document.addEventListener('DOMContentLoaded', function() {
    // 1. VARIABLES DE ESTADO Y SESIÓN
    const USUARIO_ID_LOGUEADO = localStorage.getItem('usuarioId');
    const USUARIO_ROL = localStorage.getItem('usuarioRol');
    const USUARIO_EMAIL = localStorage.getItem('usuarioEmail');

    // idUsuarioVisualizado cambia si el SUPERADMIN elige a otro usuario
    let idUsuarioVisualizado = USUARIO_ID_LOGUEADO;

    if (!USUARIO_ID_LOGUEADO) {
        window.location.href = '/login.html';
        return;
    }

    // 2. GESTIÓN DE CERRAR SESIÓN
    document.getElementById('btn-logout').addEventListener('click', () => {
        localStorage.clear();
        window.location.href = '/login.html';
    });

    // 3. TABLÓN DE NOTIFICACIONES (Lógica siempre visible para usuarios)
    function cargarNotificaciones() {
        // El SUPERADMIN no ve el tablón de avisos personales
        if (USUARIO_ROL === 'SUPERADMIN') return;

        const lista = document.getElementById('lista-notificaciones');
        const seccion = document.getElementById('seccion-notificaciones');

        // El tablón se muestra siempre
        seccion.style.display = 'block';

        fetch(`/api/notificaciones/usuario/${USUARIO_ID_LOGUEADO}`)
            .then(res => {
                if (!res.ok) throw new Error("Error en el servidor");
                return res.json();
            })
            .then(data => {
                lista.innerHTML = '';

                if (data && data.length > 0) {
                    // Si el administrador hizo cambios reales
                    data.forEach(n => {
                        const li = document.createElement('li');
                        li.className = 'notificacion-item';
                        li.innerHTML = `<span><strong>AVISO:</strong> ${n.mensaje}</span>`;
                        lista.appendChild(li);
                    });
                } else {
                    // Estado por defecto si no hay notificaciones nuevas
                    const li = document.createElement('li');
                    li.className = 'notificacion-item';
                    li.innerHTML = `<span>No hay avisos nuevos. Todo está al día en las últimas 24h.</span>`;
                    lista.appendChild(li);
                }
            })
            .catch(err => {
                console.error("Tablón offline:", err);
                lista.innerHTML = '<li class="notificacion-item">Sincronizando avisos con el servidor...</li>';
            });
    }

    const btnLimpiar = document.getElementById('btn-limpiar-notif');
    if (btnLimpiar) {
        btnLimpiar.addEventListener('click', () => {
            fetch(`/api/notificaciones/usuario/${USUARIO_ID_LOGUEADO}/leer`, { method: 'POST' })
                .then(() => {
                    cargarNotificaciones(); // Recarga para mostrar el mensaje de "Todo al día"
                });
        });
    }

    // 4. CARGAR MOVIMIENTOS Y ACTUALIZAR SALDO
    function cargarMovimientos() {
        fetch(`/api/movimientos/usuario/${idUsuarioVisualizado}`)
            .then(res => res.json())
            .then(data => {
                calendar.removeAllEvents();
                let saldoTotal = 0;

                const eventos = data.map(m => {
                    const importeNum = parseFloat(m.importe) || 0;
                    if (m.categoria === 'INGRESO') {
                        saldoTotal += importeNum;
                    } else {
                        saldoTotal -= importeNum;
                    }

                    return {
                        id: m.id,
                        title: `${m.descripcion}: ${importeNum.toFixed(2)}€`,
                        start: m.fecha,
                        color: m.categoria === 'INGRESO' ? '#15803d' : '#be123c',
                        extendedProps: m
                    };
                });

                calendar.addEventSource(eventos);
                actualizarSaldo(saldoTotal);
            })
            .catch(err => console.error("Error cargando movimientos:", err));
    }

    function actualizarSaldo(total) {
        const el = document.getElementById('saldo-actual');
        if (el) {
            el.textContent = total.toFixed(2) + " €";
            el.className = total > 0 ? 'saldo-positivo' : (total < 0 ? 'saldo-negativo' : 'saldo-cero');
        }
    }

    // 5. INICIALIZAR CALENDARIO (FullCalendar)
    const calendarEl = document.getElementById('calendar');
    const calendar = new FullCalendar.Calendar(calendarEl, {
        initialView: 'dayGridMonth',
        locale: 'es',
        headerToolbar: {
            left: 'prev,next today',
            center: 'title',
            right: ''
        },
        dateClick: (info) => abrirModalCrear(info.dateStr),
        eventClick: (info) => abrirModalEditar(info.event)
    });
    calendar.render();

    // 6. GESTIÓN DE MODALES (CREAR / EDITAR / ELIMINAR)
    const modal = document.getElementById('modal-movimiento');
    const form = document.getElementById('form-movimiento');

    function abrirModalCrear(fecha) {
        form.reset();
        document.getElementById('movimiento-id').value = '';
        document.getElementById('movimiento-fecha').value = fecha;
        document.getElementById('fecha-seleccionada-texto').textContent = fecha;
        document.getElementById('btn-eliminar').style.display = 'none';
        modal.className = 'modal-visible';
    }

    function abrirModalEditar(evento) {
        const m = evento.extendedProps;
        document.getElementById('movimiento-id').value = evento.id;
        document.getElementById('movimiento-descripcion').value = m.descripcion;
        document.getElementById('movimiento-importe').value = m.importe;
        document.getElementById('movimiento-categoria').value = m.categoria;
        document.getElementById('movimiento-fecha').value = m.fecha;
        document.getElementById('fecha-seleccionada-texto').textContent = m.fecha;
        document.getElementById('btn-eliminar').style.display = 'block';
        modal.className = 'modal-visible';
    }

    form.addEventListener('submit', (e) => {
        e.preventDefault();
        const id = document.getElementById('movimiento-id').value;

        const params = new URLSearchParams();
        params.append('descripcion', document.getElementById('movimiento-descripcion').value);
        params.append('importe', document.getElementById('movimiento-importe').value);
        params.append('categoria', document.getElementById('movimiento-categoria').value);
        params.append('fecha', document.getElementById('movimiento-fecha').value);
        params.append('usuarioId', idUsuarioVisualizado);
        params.append('adminId', USUARIO_ID_LOGUEADO);

        fetch(id ? `/api/movimientos/${id}` : '/api/movimientos', {
            method: id ? 'PUT' : 'POST',
            body: params
        }).then(res => {
            if (res.ok) {
                modal.className = 'modal-oculto';
                cargarMovimientos();
            } else {
                alert("Error al guardar los cambios.");
            }
        });
    });

    document.getElementById('btn-cancelar').addEventListener('click', () => {
        modal.className = 'modal-oculto';
    });

    document.getElementById('btn-eliminar').addEventListener('click', () => {
        const id = document.getElementById('movimiento-id').value;
        if (!id) return;
        fetch(`/api/movimientos/${id}?adminId=${USUARIO_ID_LOGUEADO}`, { method: 'DELETE' })
            .then(res => {
                if (res.ok) {
                    modal.className = 'modal-oculto';
                    cargarMovimientos();
                }
            });
    });

    // 7. TRANSFERENCIAS (CON NOMBRE DE RECEPTOR)
    document.getElementById('form-transferencia').addEventListener('submit', (e) => {
        e.preventDefault();
        const selectReceptor = document.getElementById('trans-receptor');
        const nombreReceptor = selectReceptor.options[selectReceptor.selectedIndex].text;
        const importe = document.getElementById('trans-importe').value;

        const p = new URLSearchParams();
        p.append('emisorId', USUARIO_ID_LOGUEADO);
        p.append('receptorId', selectReceptor.value);
        p.append('importe', importe);
        p.append('concepto', USUARIO_EMAIL || "Usuario " + USUARIO_ID_LOGUEADO);

        fetch('/api/movimientos/transferencia', { method: 'POST', body: p })
            .then(res => {
                if(res.ok) {
                    alert(`Has enviado ${importe}€ a ${nombreReceptor}`);
                    location.reload();
                } else {
                    alert("Error en la transferencia");
                }
            });
    });

    // 8. SELECTORES Y CARGA INICIAL DE USUARIOS
    function cargarUsuarios() {
        fetch('/api/auth/usuarios')
            .then(res => res.json())
            .then(usuarios => {
                const selectTrans = document.getElementById('trans-receptor');
                const selectAdmin = document.getElementById('selector-usuarios');

                if(selectTrans) selectTrans.innerHTML = '<option value="">Seleccione un usuario...</option>';

                usuarios.forEach(u => {
                    if (u.id != USUARIO_ID_LOGUEADO) {
                        // Select de transferencia
                        if(selectTrans) {
                            let opt = document.createElement('option');
                            opt.value = u.id; opt.textContent = u.email;
                            selectTrans.appendChild(opt);
                        }
                        // Select de vista SUPERADMIN
                        if (USUARIO_ROL === 'SUPERADMIN' && selectAdmin) {
                            let opt = document.createElement('option');
                            opt.value = u.id; opt.textContent = u.email;
                            selectAdmin.appendChild(opt);
                        }
                    }
                });
            });
    }

    // Lógica para cambiar de usuario si es SUPERADMIN
    if (USUARIO_ROL === 'SUPERADMIN') {
        const selectorAdmin = document.getElementById('selector-usuarios');
        document.getElementById('panel-superadmin').style.display = 'block';
        selectorAdmin.addEventListener('change', (e) => {
            idUsuarioVisualizado = e.target.value || USUARIO_ID_LOGUEADO;
            cargarMovimientos();
        });
    }

    // LANZAMIENTO INICIAL
    cargarMovimientos();
    cargarUsuarios();
    cargarNotificaciones();
});