package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class Main extends Application {

	PatientMenu p = new PatientMenu();
	ParentList pList = p.getParentList();
    conditionsList cList = new conditionsList();

    @Override
    public void start(Stage primaryStage) {
        try {
            BorderPane root = mainMenu();
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

            primaryStage.setScene(scene);
            primaryStage.setTitle("Medical Patient Monitoring and Treatment Tracker");
            primaryStage.setMaximized(true); 
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }

    public BorderPane mainMenu() {
        BorderPane root = new BorderPane();
        MenuBar bar = new MenuBar();

        // Menu Patients
        Menu patientsMenu = new Menu("Patients");
        MenuItem openPatients = new MenuItem("Open Patient Menu");
        openPatients.setOnAction(e -> p.showPatien());
        patientsMenu.getItems().add(openPatients);

        // Menu Treatments
        Menu treatmentsMenu = new Menu("Treatments");
        MenuItem openTreatments = new MenuItem("Open Treatments Menu");
        TreatmentsMenu t = new TreatmentsMenu(p.getParentList());
        openTreatments.setOnAction(e -> t.ShowTreatments());
        treatmentsMenu.getItems().add(openTreatments);

        // Menu Medications
        Menu medicationsMenu = new Menu("Medications");
        MenuItem openMedications = new MenuItem("Open Medications Menu");
        MedicationsMenu m = new MedicationsMenu(p.getParentList());
        openMedications.setOnAction(e -> m.showMedications());
        medicationsMenu.getItems().add(openMedications);

        // Menu Conditions
        Menu canditionMenu = new Menu("Conditions");
        MenuItem openConditions = new MenuItem("Open Conditions Menu");
        CanditionMenu c = new CanditionMenu();
        openConditions.setOnAction(e -> c.ShowCandition());
        canditionMenu.getItems().add(openConditions);

        // Menu Symptoms
        Menu symptomsMenu = new Menu("Symptoms");
        MenuItem openSymptoms = new MenuItem("Open Symptoms Menu");
        SymptomMenu s=new SymptomMenu();
        symptomsMenu.getItems().add(openSymptoms);
        openSymptoms.setOnAction(e->{
        	s.showSymptomMenu();      	
        });
        
        // Menu Reports
        Menu reportsMenu = new Menu("Reports");

        MenuItem conditionSummaryItem = new MenuItem("Condition Summary Report");
        conditionSummaryItem.setOnAction(e -> showReport("Condition Summary", cList.getConditionSummaryText(pList.allPatients)));

        MenuItem patientTreatmentItem = new MenuItem("Patient Treatment Report");
        patientTreatmentItem.setOnAction(e -> showReport("Patient Treatment Report", pList.getPatientTreatmentText()));

        MenuItem medicationAdherenceItem = new MenuItem("Medication Adherence Report");
        medicationAdherenceItem.setOnAction(e -> showReport("Medication Adherence Report", pList.getMedicationAdherenceText()));

        reportsMenu.getItems().addAll(conditionSummaryItem, patientTreatmentItem, medicationAdherenceItem);

        // Add all menus to MenuBar
        bar.getMenus().addAll(patientsMenu, treatmentsMenu, medicationsMenu, canditionMenu, symptomsMenu, reportsMenu);

        // Set MenuBar at top
        root.setTop(bar);

        return root;
    }

    // Helper method to show reports in a new window
    private void showReport(String title, String content) {
        Stage stage = new Stage();
        TextArea area = new TextArea(content);
        area.setPrefSize(600, 400);
        area.setEditable(false);
        VBox vbox = new VBox(10, area);
        Scene scene = new Scene(vbox, 620, 420);
        stage.setScene(scene);
        stage.setTitle(title);
        stage.setMaximized(true);
        stage.show();
    }
}
