module app.aula3ltgit {
    requires javafx.controls;
    requires javafx.fxml;


    opens app.aula3ltgit to javafx.fxml;
    exports app.aula3ltgit;
}