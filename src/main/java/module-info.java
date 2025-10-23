module com.example.expensetrackerfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    exports com.example.expensetrackerfx;
    opens com.example.expensetrackerfx to javafx.fxml, javafx.graphics;
}