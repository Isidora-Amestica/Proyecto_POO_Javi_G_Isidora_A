module cl.rutapet.rutapet {
    requires javafx.controls;
    requires javafx.fxml;


    opens cl.rutapet.rutapet to javafx.fxml;
    exports cl.rutapet.rutapet;
}