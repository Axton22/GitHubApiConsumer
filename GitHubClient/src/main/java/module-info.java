module com.una.githubclient {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires org.json;
    requires java.base;

    // Permite que JavaFX acceda reflexivamente a los paquetes con FXML
    opens com.una.githubclient to javafx.fxml;
    opens com.una.githubclient.Ui to javafx.fxml;
    
    opens com.una.githubclient.Domain to javafx.base;

    exports com.una.githubclient;
}
