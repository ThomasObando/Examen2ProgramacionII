package com.example.view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import com.example.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal de la interfaz gráfica.
 * Implementa los flujos de investigador y colaborador.
 */
public class MainApp {
    // Escenario principal
    private static Stage primaryStage;
    // Datos en memoria
    private static List<Investigador> investigadores = new ArrayList<>();
    private static List<Proyecto> proyectos = new ArrayList<>();
    private static Colaborador colaboradorActual = new Colaborador();

    // Etiquetas personalizables
    public static String labelResponsableText = "Responsable:";
    public static String labelNombreText      = "Nombre Proyecto:";
    public static String labelDescripcionText = "Descripción:";

    /**
     * Arranca la interfaz de usuario.
     */
    @SuppressWarnings("exports")
    public static void initPrimaryStage(Stage stage) {
        primaryStage = stage;
        seedData();
        showUserTypeSelection();
    }

    /**
     * Carga datos de ejemplo.
     */
    private static void seedData() {
        investigadores.add(new Investigador("Sebastian Uquillas",  "https://Sebas.Software.com",   "Desarrollo De Juegos"));
        investigadores.add(new Investigador("Luis Gómez", "https://luis.example.com",  "Biotecnología"));
        investigadores.add(new Investigador("Thomas Obando","https://Thomas.Software.com","Inteligencia Artificial"));
        investigadores.add(new Investigador("Esteban Jacome",  "https://Esteban.Software.com",   "Bioseguridad"));
        investigadores.add(new Investigador("Valeska Quijano", "https://Valeska.Software.com",  "Robotica"));
        investigadores.add(new Investigador("Alex Analuisa","https://Alex.Software.com","Electronica"));
    }

    /**
     * Ventana inicial: elegir rol.
     */
    private static void showUserTypeSelection() {
        primaryStage.setTitle("Bienvenido");
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        Button btnInv = new Button("Soy Investigador");
        btnInv.setOnAction(e -> showInvestigadorMenu());
        Button btnCol = new Button("Soy Colaborador");
        btnCol.setOnAction(e -> showColaboradorMenu());
        Button btnProjects = new Button("Ver Proyectos");
        btnProjects.setOnAction(e -> showColaboradorProjects());
        Button btnSalir = new Button("Salir");
        btnSalir.setOnAction(e -> primaryStage.close());
        root.getChildren().addAll(btnInv, btnCol, btnProjects, btnSalir);
        primaryStage.setScene(new Scene(root, 300, 200));
        primaryStage.show();
    }

    // ----- FLUJO INVESTIGADOR -----

    /**
     * Menú del investigador.
     */
    private static void showInvestigadorMenu() {
        primaryStage.setTitle("Investigador");
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        Button btnCrear    = new Button("Crear Proyecto");
        btnCrear.setOnAction(e -> showProjectTypeSelection());
        Button btnCancelar = new Button("Cancelar");
        btnCancelar.setOnAction(e -> showUserTypeSelection());
        root.getChildren().addAll(btnCrear, btnCancelar);
        primaryStage.setScene(new Scene(root, 300, 150));
    }

    /**
     * Selección de tipo de proyecto.
     */
    private static void showProjectTypeSelection() {
        primaryStage.setTitle("Tipo de Proyecto");
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        Button btnInv = new Button("Proyecto de Investigación");
        btnInv.setOnAction(e -> showProyectoForm(false));
        Button btnEmp = new Button("Proyecto de Emprendimiento");
        btnEmp.setOnAction(e -> showProyectoForm(true));
        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(e -> showInvestigadorMenu());
        root.getChildren().addAll(btnInv, btnEmp, btnVolver);
        primaryStage.setScene(new Scene(root, 300, 180));
    }

    /**
     * Formulario para crear un proyecto.
     * @param isEmprendimiento indica si es de emprendimiento.
     */
    private static void showProyectoForm(boolean isEmprendimiento) {
        primaryStage.setTitle(isEmprendimiento ? "Nuevo Emprendimiento" : "Nuevo Proyecto de Investigación");
        GridPane grid = new GridPane();
        grid.setVgap(10);
        grid.setHgap(10);
        grid.setPadding(new Insets(20));
        ColumnConstraints c1 = new ColumnConstraints(); c1.setMinWidth(130);
        ColumnConstraints c2 = new ColumnConstraints(); c2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(c1, c2);

        // Responsable y ver perfil
        grid.add(new Label(labelResponsableText), 0, 0);
        ChoiceBox<Investigador> cbResp = new ChoiceBox<>(); cbResp.getItems().addAll(investigadores);
        Button btnPerfil = new Button("Ver perfil");
        btnPerfil.setOnAction(e -> {
            Investigador sel = cbResp.getValue(); if (sel != null) showInvestigadorProfile(sel);
        });
        grid.add(new HBox(5, cbResp, btnPerfil), 1, 0);

        // Nombre
        grid.add(new Label(labelNombreText), 0, 1);
        TextField tfNombre = new TextField(); grid.add(tfNombre, 1, 1);

        // Descripción
        grid.add(new Label(labelDescripcionText), 0, 2);
        TextArea taDesc = new TextArea(); taDesc.setPrefRowCount(3);
        grid.add(taDesc, 1, 2);

        // URL Video
        grid.add(new Label("URL Video:"), 0, 3);
        TextField tfUrl = new TextField(); grid.add(tfUrl, 1, 3);

        // Monto objetivo
        TextField tfMonto = new TextField();
        if (isEmprendimiento) {
            grid.add(new Label("Monto a conseguir:"), 0, 4);
            grid.add(tfMonto, 1, 4);
        }

        // Botones
        Button btnNext = new Button("Siguiente"), btnBack = new Button("Volver");
        grid.add(new HBox(10, btnNext, btnBack), 1, isEmprendimiento ? 5 : 4);

        btnNext.setOnAction(e -> {
            Investigador resp = cbResp.getValue(); String nombre = tfNombre.getText().trim();
            if (resp != null && !nombre.isEmpty()) {
                Proyecto p;
                if (isEmprendimiento) {
                    ProyectoEmprendimiento emp = new ProyectoEmprendimiento();
                    emp.setNombre(nombre);
                    emp.setDescripcion(taDesc.getText().trim());
                    emp.setUrlVideo(tfUrl.getText().trim());
                    emp.setResponsable(resp);
                    try { emp.setMetaFinanciamiento(Double.parseDouble(tfMonto.getText().trim())); }
                    catch (NumberFormatException ex) { emp.setMetaFinanciamiento(0); }
                    p = emp;
                } else {
                    ProyectoInvestigacion inv = new ProyectoInvestigacion();
                    inv.setNombre(nombre);
                    inv.setDescripcion(taDesc.getText().trim());
                    inv.setUrlVideo(tfUrl.getText().trim());
                    inv.setResponsable(resp);
                    p = inv;
                }
                p.getInvestigadoresAsociados().add(resp);
                showAssociateInvestigators(p);
            }
        });
        btnBack.setOnAction(e -> showProjectTypeSelection());

        primaryStage.setScene(new Scene(grid, 520, isEmprendimiento ? 420 : 370));
    }

    /**
     * Ventana para asociar investigadores.
     */
    private static void showAssociateInvestigators(Proyecto proyecto) {
        primaryStage.setTitle("Asociar Investigadores");
        VBox root = new VBox(10); root.setPadding(new Insets(20));

        Label lbl = new Label("Seleccione hasta 4 investigadores:");
        ChoiceBox<Investigador> cb = new ChoiceBox<>();
        investigadores.stream().filter(i -> !i.equals(proyecto.getResponsable())).forEach(cb.getItems()::add);

        List<Investigador> asociados = new ArrayList<>();
        Button btnAdd = new Button("Agregar");
        ListView<Investigador> lv = new ListView<>();
        btnAdd.setOnAction(e -> {
            Investigador sel = cb.getValue();
            if (sel != null && asociados.size()<4 && !asociados.contains(sel)) {
                asociados.add(sel);
                lv.getItems().add(sel);
            }
        });
        lv.setOnMouseClicked(ev -> {
            if (ev.getClickCount()==2 && ev.getButton()==MouseButton.PRIMARY) {
                Investigador sel = lv.getSelectionModel().getSelectedItem();
                if (sel!=null) showInvestigadorProfile(sel);
            }
        });

        Button btnConfirm = new Button("Confirmar Registro"), btnCancel = new Button("Cancelar");
        btnConfirm.setOnAction(e -> { proyecto.getInvestigadoresAsociados().addAll(asociados); proyectos.add(proyecto); showRegistrationResult(proyecto); });
        btnCancel.setOnAction(e -> showInvestigadorMenu());

        root.getChildren().addAll(lbl, new HBox(5,cb,btnAdd), lv, new HBox(10,btnConfirm,btnCancel));
        primaryStage.setScene(new Scene(root,450,360));
    }

    /**
     * Mostrar registro de proyecto exitoso.
     */
    private static void showRegistrationResult(Proyecto proyecto) {
        Stage d = new Stage(); d.initModality(Modality.APPLICATION_MODAL);
        VBox box = new VBox(10); box.setPadding(new Insets(20));
        ListView<String> lv = new ListView<>();
        proyecto.getInvestigadoresAsociados().forEach(i -> lv.getItems().add(i.getNombre()));
        box.getChildren().addAll(new Label("Proyecto: "+proyecto.getNombre()), new Label("Investigadores:"), lv);
        Button ok = new Button("Aceptar"); ok.setOnAction(e->{ d.close(); showInvestigadorMenu(); });
        box.getChildren().add(ok);
        d.setScene(new Scene(box,300,300)); d.showAndWait();
    }

    /**
     * Diálogo de perfil de investigador.
     */
    private static void showInvestigadorProfile(Investigador inv) {
        Stage dialog = new Stage(); dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle(inv.getNombre());
        VBox box = new VBox(10); box.setPadding(new Insets(20));
        box.getChildren().addAll(new Label("Nombre: "+inv.getNombre()),
            new Label("Página Web: "+inv.getPaginaWeb()), new Label("Área Experiencia: "+inv.getAreaExperiencia()));
        Button close = new Button("Cerrar"); close.setOnAction(e->dialog.close());
        box.getChildren().add(close);
        dialog.setScene(new Scene(box,300,200)); dialog.showAndWait();
    }

    // ----- FLUJO COLABORADOR -----

    /**
     * Menú principal de colaborador.
     */
    private static void showColaboradorMenu() {
        primaryStage.setTitle("Colaborador");
        VBox root = new VBox(10); root.setPadding(new Insets(20));
        Button btnProj = new Button("Proyectos"); btnProj.setOnAction(e->showColaboradorProjects());
        Button btnPerfil = new Button("Perfil"); btnPerfil.setOnAction(e->showColaboradorProfile());
        Button btnVolver = new Button("Volver al inicio"); btnVolver.setOnAction(e->showUserTypeSelection());
        Button btnSalir = new Button("Salir aplicación"); btnSalir.setOnAction(e->primaryStage.close());
        root.getChildren().addAll(btnProj,btnPerfil,btnVolver,btnSalir);
        primaryStage.setScene(new Scene(root,300,180));
    }

    /**
     * Lista de proyectos para colaborador.
     */
    private static void showColaboradorProjects() {
        primaryStage.setTitle("Lista de Proyectos");
        ListView<Proyecto> lv = new ListView<>(); lv.getItems().addAll(proyectos);
        lv.setCellFactory(list -> new ListCell<>(){
            @Override protected void updateItem(Proyecto item, boolean empty){
                super.updateItem(item,empty);
                setText(empty||item==null?null:item.getNombre());
            }
        });
        lv.setOnMouseClicked(e-> { if(e.getClickCount()==2) showProjectDetail(lv.getSelectionModel().getSelectedItem()); });
        Button back = new Button("Volver"); back.setOnAction(e->showColaboradorMenu());
        VBox root = new VBox(10,lv,back); root.setPadding(new Insets(20));
        primaryStage.setScene(new Scene(root,400,300));
    }

    /**
     * Detalle de proyecto (seguir y donar).
     */
    private static void showProjectDetail(Proyecto p) {
        Stage d = new Stage(); d.initModality(Modality.APPLICATION_MODAL);
        VBox box = new VBox(10); box.setPadding(new Insets(20));
        box.getChildren().addAll(new Label("Nombre: "+p.getNombre()), new Label("Descripción: "+p.getDescripcion()),
            new Label("URL Video: "+p.getUrlVideo()), new Label("Responsable: "+p.getResponsable().getNombre()),
            new Label("Investigadores: "+p.getInvestigadoresAsociados()));
        if(p instanceof ProyectoEmprendimiento){ ProyectoEmprendimiento emp=(ProyectoEmprendimiento)p;
            box.getChildren().add(new Label("Meta: "+emp.getMetaFinanciamiento()));
            Button don = new Button("Donar");
            don.setOnAction(e->{
                if(!colaboradorActual.getProyectosSeguidos().contains(p)){
                    showAlert("Aviso","Debes seguir el proyecto antes de donar.");
                } else { showDonateDialog(emp); d.close(); }
            });
            box.getChildren().add(don);
        }
        Button seg=new Button("Seguir"); seg.setOnAction(e->{ colaboradorActual.seguirProyecto(p); showAlert("Éxito","Ahora sigues este proyecto."); d.close(); });
        Button close=new Button("Cerrar"); close.setOnAction(e->d.close());
        box.getChildren().addAll(seg,close);
        d.setScene(new Scene(box,350,450)); d.showAndWait();
    }

    /**
     * Diálogo para donar a un emprendimiento.
     */
    private static void showDonateDialog(ProyectoEmprendimiento emp) {
        Stage d=new Stage(); d.initModality(Modality.APPLICATION_MODAL);
        VBox box=new VBox(10); box.setPadding(new Insets(20));
        TextField tf=new TextField();
        Button don=new Button("Donar");
        don.setOnAction(e->{ double m; try{ m=Double.parseDouble(tf.getText().trim()); }catch(NumberFormatException ex){ m=-1; }
            double restante=emp.getMetaFinanciamiento()-emp.getFinanciamiento();
            if(m>0 && m<=restante){ colaboradorActual.donar(emp,m); showAlert("Donación exitosa","Gracias por donar $"+m); d.close(); }
            else showAlert("Error","Monto inválido o supera meta");
        });
        Button cancel=new Button("Cancelar"); cancel.setOnAction(e->d.close());
        box.getChildren().addAll(new Label("Monto:"),tf,new HBox(10,don,cancel));
        d.setScene(new Scene(box,300,200)); d.showAndWait();
    }

    /**
     * Perfil del colaborador: proyectos seguidos y total donado.
     */
    private static void showColaboradorProfile() {
        primaryStage.setTitle("Perfil Colaborador");
        VBox box=new VBox(10); box.setPadding(new Insets(20));
        ListView<Proyecto> lv=new ListView<>(); lv.getItems().addAll(colaboradorActual.getProyectosSeguidos());
        lv.setCellFactory(list->new ListCell<>(){ @Override protected void updateItem(Proyecto item,boolean empty){ super.updateItem(item,empty); setText(empty||item==null?null:item.getNombre()); }});
        Label total=new Label("Total donado: $"+colaboradorActual.getCantidadDonadaTotal());
        Button back=new Button("Volver"); back.setOnAction(e->showColaboradorMenu());
        box.getChildren().addAll(new Label("Proyectos seguidos:"),lv,total,back);
        primaryStage.setScene(new Scene(box,400,300));
    }

    /**
     * Muestra alertas informativas.
     */
    private static void showAlert(String title,String msg){
        Alert alert=new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

