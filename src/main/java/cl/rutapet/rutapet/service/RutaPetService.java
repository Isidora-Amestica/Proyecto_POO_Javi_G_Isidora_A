package cl.rutapet.rutapet.service;

import cl.rutapet.rutapet.dao.ClienteDAO;
import cl.rutapet.rutapet.dao.TrasladoDAO;
import cl.rutapet.rutapet.model.Cliente;
import cl.rutapet.rutapet.model.Traslado;
import cl.rutapet.rutapet.model.TrasladoAereo;
import cl.rutapet.rutapet.model.TrasladoTerrestre;

import java.sql.SQLException;
import java.util.List;

public class RutaPetService {
    private final ClienteDAO clienteDAO;
    private final TrasladoDAO trasladoDAO;

    public RutaPetService() {
        this.clienteDAO = new ClienteDAO();
        this.trasladoDAO = new TrasladoDAO();
    }

    public List<Cliente> obtenerClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }

    public void registrarCliente(String rut, String nombreCompleto, String telefono) throws Exception {
        if (rut == null || rut.isBlank() || nombreCompleto == null || nombreCompleto.isBlank() || telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("Todos los campos del cliente son obligatorios.");
        }
        if (telefono.trim().length() != 9) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos (ej. 912345678).");
        }
        if (clienteDAO.existeRut(rut.trim())) {
            throw new IllegalArgumentException("Ya existe un cliente registrado con ese RUT.");
        }
        clienteDAO.insertar(new Cliente(rut.trim(), nombreCompleto.trim(), telefono.trim()));
    }

    public void actualizarCliente(String rut, String nombreCompleto, String telefono) throws Exception {
        if (rut == null || rut.isBlank() || nombreCompleto == null || nombreCompleto.isBlank() || telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("Todos los campos del cliente son obligatorios.");
        }
        if (telefono.trim().length() != 9) {
            throw new IllegalArgumentException("El teléfono debe tener exactamente 9 dígitos (ej. 912345678).");
        }
        if (!clienteDAO.existeRut(rut.trim())) {
            throw new IllegalArgumentException("No existe un cliente con el RUT indicado.");
        }
        clienteDAO.actualizar(new Cliente(rut.trim(), nombreCompleto.trim(), telefono.trim()));
    }

    public void eliminarCliente(String rut) throws Exception {
        if (rut == null || rut.isBlank()) {
            throw new IllegalArgumentException("Selecciona un cliente para eliminar.");
        }
        try {
            clienteDAO.eliminar(rut.trim());
        } catch (SQLException e) {
            if ("23000".equals(e.getSQLState())) {
                throw new IllegalArgumentException("No se puede eliminar el cliente porque tiene traslados registrados.");
            }
            throw e;
        }
    }

    public List<Traslado> obtenerTraslados() throws SQLException {
        return trasladoDAO.listarTodos();
    }

    public void registrarTrasladoTerrestre(String codigo, Cliente cliente, String nombreMascota, String especie, double pesoKg, String ciudadDestino, String estado, int distanciaKm, String tipoVehiculo) throws Exception {
        validarDatosComunesTraslado(codigo, cliente, nombreMascota, especie, pesoKg, ciudadDestino, estado);
        if (distanciaKm < 1 || distanciaKm > 3000) {
            throw new IllegalArgumentException("La distancia debe estar entre 1 y 3000 km.");
        }
        if (tipoVehiculo == null || tipoVehiculo.isBlank()) {
            throw new IllegalArgumentException("Selecciona un tipo de vehículo.");
        }
        TrasladoTerrestre traslado = new TrasladoTerrestre(
                codigo.trim(),
                cliente.getRut(),
                nombreMascota.trim(),
                especie,
                pesoKg,
                ciudadDestino.trim(),
                estado,
                distanciaKm,
                tipoVehiculo
        );
        trasladoDAO.insertar(traslado);
    }

    public void registrarTrasladoAereo(String codigo, Cliente cliente, String nombreMascota, String especie, double pesoKg, String ciudadDestino, String estado, int horasVuelo, String tamanoJaula) throws Exception {
        validarDatosComunesTraslado(codigo, cliente, nombreMascota, especie, pesoKg, ciudadDestino, estado);
        if (horasVuelo < 1 || horasVuelo > 24) {
            throw new IllegalArgumentException("Las horas de vuelo deben estar entre 1 y 24 horas.");
        }
        if (tamanoJaula == null || tamanoJaula.isBlank()) {
            throw new IllegalArgumentException("Selecciona un tamaño de jaula.");
        }
        TrasladoAereo traslado = new TrasladoAereo(
                codigo.trim(),
                cliente.getRut(),
                nombreMascota.trim(),
                especie,
                pesoKg,
                ciudadDestino.trim(),
                estado,
                horasVuelo,
                tamanoJaula
        );
        trasladoDAO.insertar(traslado);
    }

    private void validarDatosComunesTraslado(String codigo, Cliente cliente, String nombreMascota, String especie, double pesoKg, String ciudadDestino, String estado) throws Exception {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Ingresa un código para el traslado.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("Selecciona un cliente.");
        }
        if (nombreMascota == null || nombreMascota.isBlank()) {
            throw new IllegalArgumentException("Ingresa el nombre de la mascota.");
        }
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("Selecciona la especie.");
        }
        if (pesoKg < 1.0 || pesoKg > 60.0) {
            throw new IllegalArgumentException("El peso debe estar entre 1.00 y 60.00 kg.");
        }
        if (ciudadDestino == null || ciudadDestino.isBlank()) {
            throw new IllegalArgumentException("Ingresa la ciudad de destino.");
        }
        if (estado == null || estado.isBlank()) {
            throw new IllegalArgumentException("Selecciona un estado.");
        }
        if (trasladoDAO.existeCodigo(codigo.trim())) {
            throw new IllegalArgumentException("Ya existe un traslado con ese código.");
        }
    }

    public void cambiarEstadoTraslado(String codigo, String nuevoEstado) throws Exception {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Selecciona un traslado de la tabla.");
        }
        if (nuevoEstado == null || nuevoEstado.isBlank()) {
            throw new IllegalArgumentException("Selecciona un estado válido.");
        }
        trasladoDAO.actualizarEstado(codigo.trim(), nuevoEstado);
    }

    public void eliminarTraslado(String codigo) throws Exception {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("Selecciona un traslado de la tabla para eliminar.");
        }
        trasladoDAO.eliminar(codigo.trim());
    }
}