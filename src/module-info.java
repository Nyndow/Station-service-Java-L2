module javafx_project {
	requires javafx.controls;
	requires java.sql;

	
	opens application to  javafx.base, javafx.graphics, javafx.fxml;
	opens application.model to javafx.base;
    opens application.service to javafx.base, javafx.fxml, javafx.graphics;
	exports application.view;
}
