module com.kaareltiitt6nts.javafxaddress {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;


    opens com.kaareltiitt6nts.javafxaddress to javafx.fxml;
    exports com.kaareltiitt6nts.javafxaddress;
    exports com.kaareltiitt6nts.javafxaddress.Model;
    opens com.kaareltiitt6nts.javafxaddress.Model to javafx.fxml;
}