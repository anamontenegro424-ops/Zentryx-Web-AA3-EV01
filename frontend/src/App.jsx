import { useState } from 'react'
import './App.css'
// Componente principal de Zentryx: administra las pantallas y el formulario de ingreso.
function App() {
  const [seccionActiva, setSeccionActiva] = useState('dashboard')

  const [visitante, setVisitante] = useState({
    nombre: '',
    documento: '',
    tipoDocumento: 'CC',
    tipoIngreso: 'Visitante',
    placa: '',
    tipoVehiculo: '',
    destino: '',
    unidad: '',
    personaAutoriza: ''
  })

  const [mensaje, setMensaje] = useState('')

  // Actualiza los campos del formulario.
  const manejarCambio = (e) => {
  const { name, value } = e.target

  setVisitante((anterior) => ({
    ...anterior,
    [name]: value
  }))

  // Oculta el mensaje anterior al modificar el formulario.
  setMensaje('')
}

 // Gestiona el envío del formulario y muestra una confirmación del registro.
  // Gestiona el registro y limpia el formulario para el siguiente ingreso.
const registrarIngreso = (e) => {
  e.preventDefault()

  setMensaje(
    `Registro preparado para ${visitante.nombre}.`
  )

  // Restablece los campos del formulario.
  setVisitante({
    nombre: '',
    documento: '',
    tipoDocumento: 'CC',
    tipoIngreso: 'Visitante',
    placa: '',
    tipoVehiculo: '',
    destino: '',
    unidad: '',
    personaAutoriza: ''
  })
}
  // Cambia la pantalla seleccionada.
  const cambiarSeccion = (seccion) => {
    setSeccionActiva(seccion)
    setMensaje('')
  }
// Define los títulos que se muestran en cada módulo del sistema.
  const titulos = {
    dashboard: 'Panel principal',
    usuarios: 'Administración de usuarios',
    roles: 'Roles y permisos',
    visitantes: 'Control de Acceso',
    vehiculos: 'Gestión de vehículos',
    ingresos: 'Control de ingresos',
    autorizaciones: 'Autorizaciones',
    consultas: 'Consultas',
    reportes: 'Reportes',
    configuracion: 'Configuración'
  }

  // Construye cada opción del menú.
  const opcionMenu = (id, texto) => (
    <a
      key={id}
      href={`#${id}`}
      onClick={(e) => {
        e.preventDefault()
        cambiarSeccion(id)
      }}
      className={seccionActiva === id ? 'activo' : ''}
    >
      {texto}
    </a>
  )
// Renderiza la estructura principal y el contenido de Zentryx.
  return (
    <div className="aplicacion">

      {/* PANEL LATERAL */}
      <aside className="menu-lateral">

        <div className="marca-zentryx">
          <div className="logo-zentryx">
            <span>Z</span>
          </div>

          <h1>ZENTRYX</h1>
          <p>Sistema integral de control de acceso</p>
        </div>
{/* Menú de navegación entre los módulos del sistema */}
        <nav>
          {opcionMenu('dashboard', 'Dashboard')}

          <div className="grupo-menu">ADMINISTRACIÓN</div>
          {opcionMenu('usuarios', 'Usuarios')}
          {opcionMenu('roles', 'Roles y permisos')}

          <div className="grupo-menu">CONTROL DE ACCESO</div>
          {opcionMenu('visitantes', 'Visitantes')}
          {opcionMenu('vehiculos', 'Vehículos')}
          {opcionMenu('ingresos', 'Ingresos')}
          {opcionMenu('autorizaciones', 'Autorizaciones')}

          <div className="grupo-menu">GESTIÓN</div>
          {opcionMenu('consultas', 'Consultas')}
          {opcionMenu('reportes', 'Reportes')}
          {opcionMenu('configuracion', 'Configuración')}

          <div className="grupo-menu">CUENTA</div>
          <a href="#cerrar-sesion">Cerrar sesión</a>
        </nav>

      </aside>

      {/* ÁREA PRINCIPAL */}
      <main className="contenido">

        <header className="encabezado">
          <h2>{titulos[seccionActiva]}</h2>
          <p>Sistema integral de control de acceso</p>
        </header>
{/* Muestra el panel principal con el resumen del sistema */}
        {/* PANTALLA DASHBOARD */}
        {seccionActiva === 'dashboard' && (
          <section className="dashboard">

            <h3>Resumen general</h3>

            <div className="tarjetas-dashboard">

              <div className="tarjeta tarjeta-azul">
                <div className="icono-tarjeta">♙</div>
                <h4>Visitantes</h4>
                <p>0</p>
                <span>Registros disponibles</span>
              </div>

              <div className="tarjeta tarjeta-verde">
                <div className="icono-tarjeta">↪</div>
                <h4>Ingresos de hoy</h4>
                <p>0</p>
                <span>Movimientos del día</span>
              </div>

              <div className="tarjeta tarjeta-amarilla">
                <div className="icono-tarjeta">🚗</div>
                <h4>Vehículos</h4>
                <p>0</p>
                <span>Vehículos registrados</span>
              </div>

              <div className="tarjeta tarjeta-turquesa">
                <div className="icono-tarjeta">♙</div>
                <h4>Usuarios activos</h4>
                <p>0</p>
                <span>Cuentas habilitadas</span>
              </div>

            </div>
{/* Área destinada a mostrar los movimientos recientes */}
            <div className="actividad-reciente">
              <h3>Movimientos recientes</h3>
              <p>
                Todavía no hay movimientos registrados.
              </p>
            </div>

          </section>
        )}

      {/* FORMULARIO PARA REGISTRAR INGRESOS */}
        {seccionActiva === 'visitantes' && (
          <section className="formulario">

            <h3>Información de Ingreso</h3>
{/* Campos para capturar los datos de identificación y destino */}
            <form onSubmit={registrarIngreso}>

              <label>Nombre completo</label>
              <input
                type="text"
                name="nombre"
                value={visitante.nombre}
                onChange={manejarCambio}
                placeholder={
  visitante.tipoIngreso === 'Residente'
    ? 'Ingrese el nombre del residente'
    : visitante.tipoIngreso === 'Empleado'
    ? 'Ingrese el nombre del empleado'
    : 'Ingrese el nombre del visitante'
}
                required
              />
{/* Permite seleccionar la categoría de persona que ingresa */}
              <label>Tipo de ingreso</label>
              <select
                name="tipoIngreso"
                value={visitante.tipoIngreso}
                onChange={manejarCambio}
              >
                <option value="Residente">Residente</option>
                <option value="Visitante">Visitante</option>
                <option value="Proveedor">Proveedor</option>
                <option value="Empleado">Empleado</option>
                <option value="Otro">Otro</option>
              </select>

              <label>Tipo de documento</label>
              <select
                name="tipoDocumento"
                value={visitante.tipoDocumento}
                onChange={manejarCambio}
              >
                <option value="CC">Cédula de ciudadanía</option>
                <option value="CE">Cédula de extranjería</option>
                <option value="PPT">Permiso por protección temporal</option>
                <option value="PAS">Pasaporte</option>
              </select>
<label>Número de documento</label>
<input
  type="text"
  name="documento"
  value={visitante.documento}
  onChange={manejarCambio}
  placeholder="Ingrese el número de documento"
  required
/>
              {visitante.tipoVehiculo !== 'Sin vehículo' && (
  <>
    <label>Placa del vehículo (opcional)</label>
    <input
      type="text"
      name="placa"
      value={visitante.placa}
      onChange={manejarCambio}
      placeholder="Ejemplo: ABC123"
    />
  </>
)}
              <label>Tipo de vehículo</label>
              <select
                name="tipoVehiculo"
                value={visitante.tipoVehiculo}
                onChange={manejarCambio}
              >
                <option value="">Seleccione el vehículo</option>
                <option value="Sin vehículo">Sin vehículo</option>
                <option value="Automóvil">Automóvil</option>
                <option value="Motocicleta">Motocicleta</option>
                <option value="Bicicleta">Bicicleta</option>
                <option value="Otro">Otro</option>
              </select>
{/* Solicita los datos de autorización cuando el ingreso lo requiere */}
              {visitante.tipoIngreso !== 'Residente' && (
                <>
                  <label>Persona que autoriza</label>
                  <input
                    type="text"
                    name="personaAutoriza"
                    value={visitante.personaAutoriza}
                    onChange={manejarCambio}
                    placeholder="Nombre de quien autoriza"
                    required={visitante.tipoIngreso === 'Visitante'}
                  />
                </>
              )}
{/* Define el lugar y la unidad a la que se dirige la persona */}
              <label>Destino</label>
              <select
                name="destino"
                value={visitante.destino}
                onChange={manejarCambio}
                required
              >
                <option value="">Seleccione el destino</option>
                <option value="Apartamento">Apartamento</option>
                <option value="Oficina">Oficina</option>
                <option value="Residente">Residente</option>
              </select>

              <label>Unidad o número de apartamento</label>
              <input
                type="text"
                name="unidad"
                value={visitante.unidad}
                onChange={manejarCambio}
                placeholder="Ejemplo: Torre 2 - 301"
                required
              />

              <button type="submit">
                Registrar Ingreso
              </button>

            </form>

            {mensaje && (
              <p className="mensaje">{mensaje}</p>
            )}

          </section>
        )}

        {/* MÓDULOS QUE DESARROLLAREMOS DESPUÉS */}
        {!['dashboard', 'visitantes'].includes(seccionActiva) && (
          <section className="modulo-pendiente">
            <h3>{titulos[seccionActiva]}</h3>

            <p>
              Este módulo se encuentra pendiente de desarrollo.
            </p>

            <p>
              Aquí se incorporarán las funciones correspondientes.
            </p>
          </section>
        )}

      </main>
    </div>
  )
}

export default App