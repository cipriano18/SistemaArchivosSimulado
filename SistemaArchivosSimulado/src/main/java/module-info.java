module project.sistemaarchivossimulado {
    requires javafx.controls;
    requires javafx.fxml;

    opens project.sistemaarchivossimulado to javafx.fxml;
    exports project.sistemaarchivossimulado;
}
