package com.hachimakidev.envioya.view;

import com.hachimakidev.envioya.controller.EnvioController;
import com.hachimakidev.envioya.model.Envio;
import com.hachimakidev.envioya.model.EnvioInternacional;
import com.hachimakidev.envioya.model.EnvioNacional;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class EnvioView {

    private EnvioController controller;

    private TableView<Envio> tablaEnvios;

    private ComboBox<String> cmbTipo;
    private TextField txtDestinatario;
    private TextField txtTarifaBase;
    private TextField txtPesoKg;

    // Controles exclusivos de EnvioNacional
    private VBox panelNacional;
    private TextField txtDistanciaKm;
    private CheckBox chkEsFragil;

    // Controles exclusivos de EnvioInternacional
    private VBox panelInternacional;
    private TextField txtDiasEstimados;
    private TextField txtImpuestoAduana;

    private Label lblEstado;

    // Guarda el ID de la fila seleccionada en la tabla (-1 indica sin selección)
    private int idSeleccionado = -1;

    public EnvioView() {
    }

    public Scene crearEscena() {
        VBox panelFormulario = crearPanelFormulario();
        VBox panelTabla = crearPanelTabla();

        HBox.setHgrow(panelTabla, Priority.ALWAYS);

        HBox raiz = new HBox(20, panelFormulario, panelTabla);
        raiz.setPadding(new Insets(20));

        cargarDatosEnTabla();

        return new Scene(raiz, 1020, 560);
    }

    private VBox crearPanelFormulario() {
        Label lblTitulo = new Label("EnvíoYa — Gestión de Envíos");
        lblTitulo.setStyle("-fx-font-size: 17px; -fx-font-weight: bold;");

        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("NACIONAL", "INTERNACIONAL");
        cmbTipo.setValue("NACIONAL");
        cmbTipo.setMaxWidth(Double.MAX_VALUE);

        txtDestinatario = new TextField();
        txtDestinatario.setPromptText("Ej: Sebastián Morales");

        txtTarifaBase = new TextField();
        txtTarifaBase.setPromptText("Ej: 6500");

        txtPesoKg = new TextField();
        txtPesoKg.setPromptText("Ej: 3");

        // Subpanel NACIONAL
        txtDistanciaKm = new TextField();
        txtDistanciaKm.setPromptText("Ej: 420");

        chkEsFragil = new CheckBox("Contenido frágil (+$3.500)");

        panelNacional = new VBox(6,
                new Label("Distancia (km):"), txtDistanciaKm,
                chkEsFragil
        );

        // Subpanel INTERNACIONAL
        txtDiasEstimados = new TextField();
        txtDiasEstimados.setPromptText("Ej: 10");

        txtImpuestoAduana = new TextField();
        txtImpuestoAduana.setPromptText("Ej: 14500");

        panelInternacional = new VBox(6,
                new Label("Días estimados:"), txtDiasEstimados,
                new Label("Impuesto aduana ($):"), txtImpuestoAduana
        );

        actualizarVisibilidadTipo();
        cmbTipo.setOnAction(e -> actualizarVisibilidadTipo());

        Button btnGuardar = new Button("Guardar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");

        btnGuardar.setOnAction(e -> accionGuardar());
        btnActualizar.setOnAction(e -> accionActualizar());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnLimpiar.setOnAction(e -> limpiarFormulario());

        HBox filaBotones = new HBox(8, btnGuardar, btnActualizar, btnEliminar, btnLimpiar);

        lblEstado = new Label("Listo.");
        lblEstado.setWrapText(true);

        VBox panel = new VBox(8,
                lblTitulo,
                new Label("Tipo de envío:"), cmbTipo,
                new Label("Destinatario:"), txtDestinatario,
                new Label("Tarifa base ($):"), txtTarifaBase,
                new Label("Peso (kg):"), txtPesoKg,
                panelNacional,
                panelInternacional,
                filaBotones,
                lblEstado
        );
        panel.setPrefWidth(330);
        return panel;
    }

    private VBox crearPanelTabla() {
        Label lblSubtitulo = new Label("Envíos Registrados en Oracle");
        lblSubtitulo.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        tablaEnvios = new TableView<>();

        TableColumn<Envio, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(50);

        TableColumn<Envio, String> colTipo = new TableColumn<>("Tipo");
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colTipo.setPrefWidth(115);

        TableColumn<Envio, String> colDestinatario = new TableColumn<>("Destinatario");
        colDestinatario.setCellValueFactory(new PropertyValueFactory<>("destinatario"));
        colDestinatario.setPrefWidth(150);

        TableColumn<Envio, Integer> colPeso = new TableColumn<>("Peso (kg)");
        colPeso.setCellValueFactory(new PropertyValueFactory<>("pesoKg"));
        colPeso.setPrefWidth(75);

        TableColumn<Envio, String> colDetalle = new TableColumn<>("Detalle");
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("detalle"));
        colDetalle.setPrefWidth(205);

        TableColumn<Envio, Integer> colCosto = new TableColumn<>("Costo Total ($)");
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));
        colCosto.setPrefWidth(115);

        tablaEnvios.getColumns().add(colId);
        tablaEnvios.getColumns().add(colTipo);
        tablaEnvios.getColumns().add(colDestinatario);
        tablaEnvios.getColumns().add(colPeso);
        tablaEnvios.getColumns().add(colDetalle);
        tablaEnvios.getColumns().add(colCosto);

        tablaEnvios.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                idSeleccionado = seleccionado.getId();
                cmbTipo.setValue(seleccionado.getTipo());
                actualizarVisibilidadTipo();

                txtDestinatario.setText(seleccionado.getDestinatario());
                txtTarifaBase.setText(String.valueOf(seleccionado.getTarifaBase()));
                txtPesoKg.setText(String.valueOf(seleccionado.getPesoKg()));

                if (seleccionado instanceof EnvioNacional nacional) {
                    txtDistanciaKm.setText(String.valueOf(nacional.getDistanciaKm()));
                    chkEsFragil.setSelected(nacional.isEsFragil());
                    txtDiasEstimados.clear();
                    txtImpuestoAduana.clear();
                } else if (seleccionado instanceof EnvioInternacional internacional) {
                    txtDiasEstimados.setText(String.valueOf(internacional.getDiasEstimados()));
                    txtImpuestoAduana.setText(String.valueOf(internacional.getImpuestoAduana()));
                    txtDistanciaKm.clear();
                    chkEsFragil.setSelected(false);
                }

                lblEstado.setText("Editando envío ID #" + idSeleccionado);
            }
        });

        VBox.setVgrow(tablaEnvios, Priority.ALWAYS);
        return new VBox(10, lblSubtitulo, tablaEnvios);
    }

    private void actualizarVisibilidadTipo() {
        boolean esNacional = "NACIONAL".equals(cmbTipo.getValue());
        panelNacional.setVisible(esNacional);
        panelNacional.setManaged(esNacional);
        panelInternacional.setVisible(!esNacional);
        panelInternacional.setManaged(!esNacional);
    }

    private void accionGuardar() {

        lblEstado.setText("Conecta el botón Guardar con EnvioController.");
    }

    private void accionActualizar() {
        if (idSeleccionado == -1) {
            lblEstado.setText("Selecciona primero un envío en la tabla.");
            return;
        }
        lblEstado.setText("Conecta el botón Actualizar con EnvioController.");
    }

    private void accionEliminar() {
        if (idSeleccionado == -1) {
            lblEstado.setText("Selecciona primero un envío en la tabla.");
            return;
        }
        controller.eliminar(idSeleccionado);
        limpiarFormulario();
        cargarDatosEnTabla();

    }

    private void cargarDatosEnTabla() {
        ObservableList<Envio> datos = FXCollections.observableArrayList(controller.listaEnvios());
        tablaEnvios.setItems(datos);
    }

    private void limpiarFormulario() {
        idSeleccionado = -1;
        cmbTipo.setValue("NACIONAL");
        actualizarVisibilidadTipo();
        txtDestinatario.clear();
        txtTarifaBase.clear();
        txtPesoKg.clear();
        txtDistanciaKm.clear();
        chkEsFragil.setSelected(false);
        txtDiasEstimados.clear();
        txtImpuestoAduana.clear();
        tablaEnvios.getSelectionModel().clearSelection();
        lblEstado.setText("Formulario limpio.");
    }
}

