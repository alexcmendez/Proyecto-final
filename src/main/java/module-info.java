module co.edu.uniquindio.parkuq {
    requires javafx.controls;
    requires javafx.fxml;

    opens co.edu.uniquindio.parkuq to javafx.graphics;
    opens co.edu.uniquindio.parkuq.ui to javafx.fxml;
    opens co.edu.uniquindio.parkuq.model to javafx.base;
    opens co.edu.uniquindio.parkuq.enums to javafx.base;

    exports co.edu.uniquindio.parkuq;
    exports co.edu.uniquindio.parkuq.model;
    exports co.edu.uniquindio.parkuq.enums;
    exports co.edu.uniquindio.parkuq.exceptions;
}
