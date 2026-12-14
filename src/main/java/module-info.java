module cl.rutapet.rutapet {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.rutapet.rutapet to javafx.fxml;
    opens cl.rutapet.rutapet.ui to javafx.fxml;
    opens cl.rutapet.rutapet.model to javafx.base;

    exports cl.rutapet.rutapet;
    exports cl.rutapet.rutapet.ui;
    exports cl.rutapet.rutapet.model;
}