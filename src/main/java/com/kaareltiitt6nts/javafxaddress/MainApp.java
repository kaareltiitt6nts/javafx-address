package com.kaareltiitt6nts.javafxaddress;

import com.kaareltiitt6nts.javafxaddress.Model.Person;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    private Stage primaryStage;
    private BorderPane root;

    private ObservableList<Person> personData = FXCollections.observableArrayList();

    private Parent loadResource(String resName) throws IOException {
        return new FXMLLoader(getClass().getResource(resName)).load();
    }

    public void start(Stage stage) throws Exception {
        this.primaryStage = stage;
        primaryStage.setTitle("Address App");

        createTempData();

        initRootLayout();
        showPersonsView();
    }

    private void createTempData() {
        personData.add(new Person("Hans", "Muster"));
        personData.add(new Person("Ruth", "Mueller"));
        personData.add(new Person("Heinz", "Kurz"));
        personData.add(new Person("Cornelia", "Meier"));
        personData.add(new Person("Werner", "Meyer"));
        personData.add(new Person("Lydia", "Kunz"));
        personData.add(new Person("Anna", "Best"));
        personData.add(new Person("Stefan", "Meier"));
        personData.add(new Person("Martin", "Mueller"));
    }

    public ObservableList<Person> getPersonData() {
        return personData;
    }

    private void initRootLayout() throws Exception {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(MainApp.class.getResource("root-layout.fxml"));
        this.root = (BorderPane)loader.load();

        Scene scene = new Scene(this.root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void showPersonsView() throws Exception {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(MainApp.class.getResource("person-overview.fxml"));
        AnchorPane view = (AnchorPane)loader.load();

        root.setCenter(view);

        PersonOverviewController controller = loader.getController();
        controller.setMainApp(this);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
