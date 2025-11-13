module com.kaareltiitt6nts.javafxaddress {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;
    requires java.prefs;
    requires jakarta.xml.bind;

    opens com.kaareltiitt6nts.javafxaddress to javafx.fxml, jakarta.xml.bind;
    opens com.kaareltiitt6nts.javafxaddress.Util to org.glassfish.jaxb.core, jakarta.xml.bind;
    exports com.kaareltiitt6nts.javafxaddress;
    exports com.kaareltiitt6nts.javafxaddress.Model;
    opens com.kaareltiitt6nts.javafxaddress.Model to javafx.fxml;
}