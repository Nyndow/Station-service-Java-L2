package application;
	
import application.controller.EntretienController;
import application.controller.PdfController;
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;

import java.util.Map;


public class Main extends Application {

	private static EntretienController entretienController = new EntretienController();
	private static PdfController pdfController = new PdfController();
	@Override
	public void start(Stage primaryStage) {
		try {
			BorderPane root = new BorderPane();
			Scene scene = new Scene(root,400,400);
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		int numFacture = 4;
		String nomClient = "Ravao";
		String immatr ="24424";
		pdfController.generatePdf(numFacture, nomClient, immatr );

	}
}
