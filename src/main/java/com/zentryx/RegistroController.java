package com.zentryx;

// Importación para manejar errores de la base de datos.
import org.springframework.dao.DataIntegrityViolationException;

// Importaciones para gestionar el controlador y las solicitudes.
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// Controlador encargado del registro de visitantes y vehículos.
@Controller
public class RegistroController {

    // Repositorio para consultar y guardar visitantes.
    private final VisitanteRepository visitanteRepository;

    // Repositorio para consultar y guardar vehículos.
    private final VehiculoVisitanteRepository vehiculoVisitanteRepository;

    // Constructor que recibe los repositorios.
    public RegistroController(
            VisitanteRepository visitanteRepository,
            VehiculoVisitanteRepository vehiculoVisitanteRepository) {

        this.visitanteRepository = visitanteRepository;
        this.vehiculoVisitanteRepository = vehiculoVisitanteRepository;
    }

    // Método encargado de recibir y procesar el formulario.
    @PostMapping("/registrar")
    @ResponseBody
    public String registrar(

            // Datos personales del visitante.
            @RequestParam String nombre,
            @RequestParam String documento,
            @RequestParam String tipoDocumento,

            // Datos opcionales del vehículo.
            @RequestParam(required = false) String placa,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String marca) {

        try {

            // Elimina espacios innecesarios al inicio y al final.
            nombre = nombre.trim();
            documento = documento.trim();
            tipoDocumento = tipoDocumento.trim();

            // Valida que el nombre no esté vacío.
            if (nombre.isEmpty()) {
                return "El nombre del visitante es obligatorio.";
            }

            // Valida que el nombre no supere los 50 caracteres.
            if (nombre.length() > 50) {
                return "El nombre no puede superar los 50 caracteres.";
            }

            // Permite letras, tildes, ñ, espacios, apóstrofes y guiones.
            if (!nombre.matches("^[\\p{L}][\\p{L} '\\-]{0,49}$")) {
                return "El nombre contiene caracteres no permitidos.";
            }

            // Valida que el documento no esté vacío.
            if (documento.isEmpty()) {
                return "El número de documento es obligatorio.";
            }

            // Valida que el documento tenga máximo 30 caracteres.
            if (documento.length() > 30) {
                return "El documento no puede superar los 30 caracteres.";
            }

            // Comprueba que el documento contenga solamente números.
            if (!documento.matches("\\d{1,30}")) {
                return "El documento debe contener solamente números.";
            }

            // Valida que se haya seleccionado un tipo de documento.
            if (tipoDocumento.isEmpty()) {
                return "Debe seleccionar un tipo de documento.";
            }

            // Busca un visitante por tipo y número de documento.
            Visitante visitanteGuardado =
                    visitanteRepository.findByTipoDocumentoAndDocumento(
                            tipoDocumento, documento);

            // Determina si el visitante es nuevo.
            boolean visitanteNuevo = visitanteGuardado == null;

            // Evita registrar un documento que ya pertenece a otro registro.
            if (visitanteNuevo
                    && visitanteRepository.existsByDocumento(documento)) {

                return "El número de documento ya está registrado.";
            }

            // Guarda los datos cuando el visitante es nuevo.
            if (visitanteNuevo) {

                Visitante visitante = new Visitante(
                        nombre, documento, tipoDocumento, null);

                visitanteGuardado = visitanteRepository.save(visitante);
            }

            // Comprueba si se ingresó una placa.
            if (placa != null && !placa.isBlank()) {

                // Elimina espacios innecesarios de la placa.
                placa = placa.trim();

                // Valida que la placa no supere los 20 caracteres.
                if (placa.length() > 20) {
                    return "La placa no puede superar los 20 caracteres.";
                }

                // Comprueba que el tipo de vehículo no supere 30 caracteres.
                if (tipo != null && tipo.length() > 30) {
                    return "El tipo de vehículo es demasiado largo.";
                }

                // Comprueba que la marca no supere 40 caracteres.
                if (marca != null && marca.length() > 40) {
                    return "La marca no puede superar los 40 caracteres.";
                }

                // Crea un nuevo vehículo.
                VehiculoVisitante vehiculo = new VehiculoVisitante();

                // Relaciona el vehículo con el visitante.
                vehiculo.setVisitante(visitanteGuardado);

                // Asigna los datos del vehículo.
                vehiculo.setPlaca(placa);
                vehiculo.setTipo(tipo);
                vehiculo.setMarca(marca);

                // Guarda el vehículo en la base de datos.
                vehiculoVisitanteRepository.save(vehiculo);
            }

            // Confirma el registro de un visitante sin vehículo.
            if (visitanteNuevo && (placa == null || placa.isBlank())) {
                return "Visitante registrado correctamente: "
                        + visitanteGuardado.getNombre();
            }

            // Confirma el registro de un visitante con vehículo.
            if (visitanteNuevo) {
                return "Visitante y vehículo registrados correctamente.";
            }

            // Confirma que se agregó un vehículo a un visitante existente.
            if (placa != null && !placa.isBlank()) {
                return "Vehículo agregado correctamente a: "
                        + visitanteGuardado.getNombre();
            }

            // Informa que el visitante ya estaba registrado.
            return "El visitante ya estaba registrado.";

        } catch (DataIntegrityViolationException e) {

            // Informa cuando ocurre un problema con las restricciones de MySQL.
            return "No fue posible guardar el registro. Verifique los datos.";
        }

    } // Fin del método registrar.

} // Fin de la clase RegistroController.