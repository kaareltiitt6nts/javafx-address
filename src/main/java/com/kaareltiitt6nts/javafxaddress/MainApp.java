package com.kaareltiitt6nts.javafxaddress;

import com.kaareltiitt6nts.javafxaddress.Model.Person;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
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

        this.primaryStage.getIcons().add(new Image("file:resources/icon_address_book.png"));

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

    public boolean showPersonEditDialog(Person person) {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(MainApp.class.getResource("person-edit.fxml"));
            AnchorPane page = (AnchorPane) loader.load();

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Edit Person");
            dialogStage.initModality(Modality.WINDOW_MODAL);
            dialogStage.initOwner(primaryStage);
            Scene scene = new Scene(page);
            dialogStage.setScene(scene);

            PersonEditDialogController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setPerson(person);

            dialogStage.showAndWait();

            return controller.isOkClicked();
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
