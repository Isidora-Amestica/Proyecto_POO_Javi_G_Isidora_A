package cl.rutapet.rutapet.ui;

import cl.rutapet.rutapet.model.Cliente;
import cl.rutapet.rutapet.model.Traslado;
import cl.rutapet.rutapet.model.TrasladoAereo;
import cl.rutapet.rutapet.model.TrasladoTerrestre;
import cl.rutapet.rutapet.service.RutaPetService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;

import java.util.List;

public class RutaPetController {

    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtNombreCliente;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TableView<Cliente> tblClientes;
    @FXML
    private TableColumn<Cliente, String> colCliRut;
    @FXML
    private TableColumn<Cliente, String> colCliNombre;
    @FXML
    private TableColumn<Cliente, String> colCliTelefono;

    @FXML
    private TextField txtCodigo;
    @FXML
    private ComboBox<Cliente> cmbCliente;
    @FXML
    private TextField txtMascota;
    @FXML
    private ComboBox<String> cmbEspecie;
    @FXML
    private TextField txtPeso;
    @FXML
    private TextField txtDestino;
    @FXML
    private ComboBox<String> cmbTipoTraslado;
    @FXML
    private HBox boxTerrestre;
    @FXML
    private TextField txtDistancia;
    @FXML
    private ComboBox<String> cmbVehiculo;
    @FXML
    private HBox boxAereo;
    @FXML
    private TextField txtHorasVuelo;
    @FXML
    private ComboBox<String> cmbJaula;
    @FXML
    private ComboBox<String> cmbEstado;
    @FXML
    private Label lblCostoEstimado;
    @FXML
    private TableView<Traslado> tblTraslados;
    @FXML
    private TableColumn<Traslado, String> colTraCodigo;
    @FXML
    private TableColumn<Traslado, String> colTraCliente;
    @FXML
    private TableColumn<Traslado, String> colTraMascota;
    @FXML
    private TableColumn<Traslado, String> colTraEspecie;
    @FXML
    private TableColumn<Traslado, Double> colTraPeso;
    @FXML
    private TableColumn<Traslado, String> colTraDestino;
    @FXML
    private TableColumn<Traslado, String> colTraTipo;
    @FXML
    private TableColumn<Traslado, String> colTraDetalle;
    @FXML
    private TableColumn<Traslado, Integer> colTraCosto;
    @FXML
    private TableColumn<Traslado, String> colTraEstado;
    @FXML
    private Label lblResumen;

    private final RutaPetService service = new RutaPetService();
    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();
    private final ObservableList<Traslado> listaTraslados = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        configurarTablas();
        configurarCombos();
        configurarSeleccionTablas();
        cargarDatos();
    }

    private void configurarTablas() {
        colCliRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colCliNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCompleto"));
        colCliTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        tblClientes.setItems(listaClientes);

        colTraCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTraCliente.setCellValueFactory(new PropertyValueFactory<>("nombreCliente"));
        colTraMascota.setCellValueFactory(new PropertyValueFactory<>("nombreMascota"));
        colTraEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colTraPeso.setCellValueFactory(new PropertyValueFactory<>("pesoKg"));
        colTraDestino.setCellValueFactory(new PropertyValueFactory<>("ciudadDestino"));
        colTraTipo.setCellValueFactory(new PropertyValueFactory<>("tipoTraslado"));
        colTraDetalle.setCellValueFactory(new PropertyValueFactory<>("detalleEspecifico"));
        colTraCosto.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));
        colTraEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        tblTraslados.setItems(listaTraslados);
    }

    private void configurarCombos() {
        cmbEspecie.setItems(FXCollections.observableArrayList("Perro", "Gato", "Otro"));
        cmbEspecie.getSelectionModel().selectFirst();

        cmbTipoTraslado.setItems(FXCollections.observableArrayList("Terrestre", "Aereo"));
        cmbTipoTraslado.getSelectionModel().selectFirst();

        cmbVehiculo.setItems(FXCollections.observableArrayList("Van climatizada", "Camioneta cerrada"));
        cmbVehiculo.getSelectionModel().selectFirst();

        cmbJaula.setItems(FXCollections.observableArrayList("Pequeña", "Mediana", "Grande"));
        cmbJaula.getSelectionModel().selectFirst();

        cmbEstado.setItems(FXCollections.observableArrayList("Pendiente de documentos", "Programado", "En tránsito", "Entregado"));
        cmbEstado.getSelectionModel().selectFirst();

        actualizarVisibilidadTipo("Terrestre");
        cmbTipoTraslado.valueProperty().addListener((obs, oldVal, newVal) -> actualizarVisibilidadTipo(newVal));
    }

    private void actualizarVisibilidadTipo(String tipo) {
        boolean esAereo = "Aereo".equalsIgnoreCase(tipo);
        boxTerrestre.setVisible(!esAereo);
        boxTerrestre.setManaged(!esAereo);
        boxAereo.setVisible(esAereo);
        boxAereo.setManaged(esAereo);
    }

    private void configurarSeleccionTablas() {
        tblClientes.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                txtRut.setText(newSel.getRut());
                txtNombreCliente.setText(newSel.getNombreCompleto());
                txtTelefono.setText(newSel.getTelefono());
            }
        });

        tblTraslados.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                txtCodigo.setText(newSel.getCodigo());
                cmbEstado.setValue(newSel.getEstado());
            }
        });
    }

    private void cargarDatos() {
        try {
            List<Cliente> clientes = service.obtenerClientes();
            listaClientes.setAll(clientes);
            cmbCliente.setItems(listaClientes);
            if (!listaClientes.isEmpty() && cmbCliente.getValue() == null) {
                cmbCliente.getSelectionModel().selectFirst();
            }

            List<Traslado> traslados = service.obtenerTraslados();
            listaTraslados.setAll(traslados);

            int totalIngresos = traslados.stream().mapToInt(Traslado::getCostoTotal).sum();
            lblResumen.setText("Total traslados: " + traslados.size() + "   |   Total recaudado: $" + totalIngresos);
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    @FXML
    private void guardarCliente() {
        try {
            service.registrarCliente(txtRut.getText(), txtNombreCliente.getText(), txtTelefono.getText());
            limpiarFormularioCliente();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente Registrado", "El cliente se guardó correctamente.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    private void actualizarCliente() {
        try {
            service.actualizarCliente(txtRut.getText(), txtNombreCliente.getText(), txtTelefono.getText());
            limpiarFormularioCliente();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente Actualizado", "Los datos del cliente fueron actualizados.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    private void eliminarCliente() {
        try {
            service.eliminarCliente(txtRut.getText());
            limpiarFormularioCliente();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Cliente Eliminado", "El cliente fue eliminado.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "No se pudo eliminar", e.getMessage());
        }
    }

    @FXML
    private void limpiarFormularioCliente() {
        txtRut.clear();
        txtNombreCliente.clear();
        txtTelefono.clear();
        tblClientes.getSelectionModel().clearSelection();
    }

    @FXML
    private void calcularTarifaPreview() {
        try {
            double peso = Double.parseDouble(txtPeso.getText().trim());
            String tipo = cmbTipoTraslado.getValue();
            Traslado preview;
            if ("Aereo".equalsIgnoreCase(tipo)) {
                int horas = Integer.parseInt(txtHorasVuelo.getText().trim());
                preview = new TrasladoAereo("TMP", "", "", "", peso, "", "", horas, cmbJaula.getValue());
            } else {
                int km = Integer.parseInt(txtDistancia.getText().trim());
                preview = new TrasladoTerrestre("TMP", "", "", "", peso, "", "", km, cmbVehiculo.getValue());
            }
            lblCostoEstimado.setText("Costo estimado: $" + preview.calcularCosto());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Datos incompletos", "Ingresa peso y distancia u horas de vuelo válidos para calcular.");
        }
    }

    @FXML
    private void registrarTraslado() {
        try {
            double peso = Double.parseDouble(txtPeso.getText().trim());
            String tipo = cmbTipoTraslado.getValue();
            if ("Aereo".equalsIgnoreCase(tipo)) {
                int horas = Integer.parseInt(txtHorasVuelo.getText().trim());
                service.registrarTrasladoAereo(
                        txtCodigo.getText(),
                        cmbCliente.getValue(),
                        txtMascota.getText(),
                        cmbEspecie.getValue(),
                        peso,
                        txtDestino.getText(),
                        cmbEstado.getValue(),
                        horas,
                        cmbJaula.getValue()
                );
            } else {
                int km = Integer.parseInt(txtDistancia.getText().trim());
                service.registrarTrasladoTerrestre(
                        txtCodigo.getText(),
                        cmbCliente.getValue(),
                        txtMascota.getText(),
                        cmbEspecie.getValue(),
                        peso,
                        txtDestino.getText(),
                        cmbEstado.getValue(),
                        km,
                        cmbVehiculo.getValue()
                );
            }
            limpiarFormularioTraslado();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Traslado Registrado", "El traslado se guardó en la base de datos.");
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Formato numérico", "Verifica que el peso, km u horas de vuelo sean números válidos.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    private void actualizarEstadoTraslado() {
        try {
            Traslado seleccionado = tblTraslados.getSelectionModel().getSelectedItem();
            String codigo = seleccionado != null ? seleccionado.getCodigo() : txtCodigo.getText();
            service.cambiarEstadoTraslado(codigo, cmbEstado.getValue());
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Estado Actualizado", "Se actualizó el estado del traslado.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        }
    }

    @FXML
    private void eliminarTraslado() {
        try {
            Traslado seleccionado = tblTraslados.getSelectionModel().getSelectedItem();
            String codigo = seleccionado != null ? seleccionado.getCodigo() : txtCodigo.getText();
            service.eliminarTraslado(codigo);
            limpiarFormularioTraslado();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Traslado Eliminado", "El traslado fue eliminado.");
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.WARNING, "No se pudo eliminar", e.getMessage());
        }
    }

    @FXML
    private void limpiarFormularioTraslado() {
        txtCodigo.clear();
        txtMascota.clear();
        txtPeso.clear();
        txtDestino.clear();
        txtDistancia.clear();
        txtHorasVuelo.clear();
        lblCostoEstimado.setText("Costo estimado: $0");
        tblTraslados.getSelectionModel().clearSelection();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}