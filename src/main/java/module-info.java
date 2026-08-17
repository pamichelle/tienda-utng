module utng.gtid2.pmga {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens utng.gtid2.pmga to javafx.fxml;
    exports utng.gtid2.pmga;
}