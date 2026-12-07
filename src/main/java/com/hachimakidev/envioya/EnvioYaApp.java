package com.hachimakidev.envioya;

import com.hachimakidev.envioya.view.EnvioView;
import javafx.application.Application;
import javafx.stage.Stage;

public class EnvioYaApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        EnvioView envioView = new EnvioView();
        primaryStage.setTitle("EnvíoYa — Gestión de Envíos y Encomiendas");
        primaryStage.setScene(envioView.crearEscena());
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

