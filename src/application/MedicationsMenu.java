package application;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MedicationsMenu {
    TableView<Medications> tableViewMedications = new TableView<>();
    MedicationsList mList = new MedicationsList();
    KeySystem ks = new KeySystem(); 

    ParentList pList;

    public MedicationsMenu(ParentList pList) {
        this.pList = pList;
    }
 // TableView for showing medications
	public void showMedications() {
		Stage stage = new Stage();	
        VBox v1 = new VBox(10);
        
        
        Button read = new Button("Read Treatments");
        read.setOnAction(e -> {
            mList.medications = new DoublyLinkList<>();
            mList.readMedications();
            ks.patientswhithMedications(pList.allPatients, mList.medications);
            refreshMedicationTable();
        });
        
        
        TableColumn<Medications, String> id = new TableColumn<>("Medication ID");
        id.setCellValueFactory(new PropertyValueFactory<>("Medication_ID"));

        TableColumn<Medications, Integer> pid = new TableColumn<>("Patient ID");
        pid.setCellValueFactory(new PropertyValueFactory<>("Patient_ID"));

        TableColumn<Medications, String> name = new TableColumn<>("Name");
        name.setCellValueFactory(new PropertyValueFactory<>("Name"));

        TableColumn<Medications, String> dose = new TableColumn<>("Dose");
        dose.setCellValueFactory(new PropertyValueFactory<>("dosage"));

        TableColumn<Medications, String> freq = new TableColumn<>("Frequency");
        freq.setCellValueFactory(new PropertyValueFactory<>("frequency"));

        tableViewMedications.getColumns().addAll(id, pid, name, dose, freq);        
        HBox h3 = new HBox(10);
        Button add = new Button("Add");
        add.setOnAction(e->{
        	showAddMedicationWindow();
        });
        Button update = new Button("Update");
        update.setOnAction(e->{
        	 Medications m = tableViewMedications.getSelectionModel().getSelectedItem();
             if (m != null)
                 showUpdateMedicationWindow(m);
        });
        Button delete = new Button("Delete");
        delete.setOnAction(e->{
        	Medications m = tableViewMedications.getSelectionModel().getSelectedItem();
            if (m != null) {
                mList.deleteMedications(m.getMedication_ID());
                refreshMedicationTable();
            }
        });
        Button back=new Button("Back");
    	back.setOnAction(e->{
    		stage.close();
    	});
        h3.getChildren().addAll(add, update, delete,back);
        ComboBox<String> sortBox = new ComboBox<>();
        sortBox.getItems().addAll("Name Asc", "Name Desc");
        sortBox.setOnAction(e -> {
            String ch = sortBox.getValue();
            if (ch == null) return;

            if (ch.equals("Name Asc")) {
                mList.sortByName();
            } else {
                mList.sortByName();
                mList.reverseList(this.mList); 
            }
            ks.patientswhithMedications(pList.allPatients, mList.medications);
            refreshMedicationTable();
        });
		 v1.getChildren().addAll(read,tableViewMedications,h3,sortBox);
	        Scene scene = new Scene(v1, 600, 400);
	        stage.setScene(scene);
	        stage.setTitle("Medications Memu");
	        stage.setMaximized(true);
	        stage.show();
	}
	// Add a new medication to the linked list
	private void showAddMedicationWindow() {
        Stage stage = new Stage();
        VBox v = new VBox(10);

        TextField idField = new TextField();
        TextField pidField = new TextField();
        TextField nameField = new TextField();
        TextField doseField = new TextField();
        TextField freField = new TextField();

        Label msg = new Label();

        HBox h1 = new HBox(5, new Label("Medication ID:"), idField);
        HBox h2 = new HBox(5, new Label("Patient ID:"), pidField);
        HBox h3 = new HBox(5, new Label("Name:"), nameField);
        HBox h4 = new HBox(5, new Label("Dose:"), doseField);
        HBox h5 = new HBox(5, new Label("Frequency:"),freField);
        Button addBtn = new Button("Add");
        addBtn.setOnAction(e -> {
            try {
                String id = idField.getText().trim();
                int pid = Integer.parseInt(pidField.getText().trim());
                String name = nameField.getText().trim();
                String dose = doseField.getText().trim();
                String fre=freField.getText().trim();
                if (id.isEmpty() || name.isEmpty() || dose.isEmpty() || fre.isEmpty()) {
                    msg.setText("All fields required!");
                    return;
                }

                Medications m = new Medications(id, pid, name, dose,fre);
                mList.addMedications(m, mList.medications.length);
                ks.patientswhithMedications(pList.allPatients, mList.medications);
                refreshMedicationTable();
                stage.close();

            } catch (Exception ex) {
                msg.setText("Invalid Input!");
            }
        });

        v.getChildren().addAll(h1, h2, h3, h4,h5, addBtn, msg);
        stage.setScene(new Scene(v, 400, 300));
        stage.setTitle("Add Medication");
        stage.setMaximized(true);
        stage.show();
    }
	private void refreshMedicationTable() {
        tableViewMedications.getItems().clear();
        Node<Medications> curr = mList.medications.getHead();

        while (curr != null) {
            tableViewMedications.getItems().add(curr.getDate());
            curr = curr.getNext();
        }
    }
	// Update selected medication in the linked list
	private void showUpdateMedicationWindow(Medications m) {
        Stage stage = new Stage();
        VBox v = new VBox(10);

        TextField idField = new TextField(m.getMedication_ID());
        TextField pidField = new TextField(String.valueOf(m.getPatient_ID()));
        TextField nameField = new TextField(m.getName());
        TextField doseField = new TextField(m.getDosage());
        TextField freqField = new TextField(m.getFrequency());

        Label msg = new Label();

        Button updateBtn = new Button("Update");
        updateBtn.setOnAction(e -> {
            try {
                String id = idField.getText().trim();
                int pid = Integer.parseInt(pidField.getText().trim());
                String name = nameField.getText().trim();
                String dose = doseField.getText().trim();
                String freq = freqField.getText().trim();

                Medications newM = new Medications(id, pid, name, dose, freq);
                mList.updateMedications(m.getMedication_ID(), newM);

                ks.patientswhithMedications(pList.allPatients, mList.medications);

                refreshMedicationTable();
                stage.close();
            } catch (NumberFormatException ex) {
                msg.setText("Patient ID must be a number");
            } catch (Exception ex) {
                msg.setText("Invalid Input!");
            }
        });

        v.getChildren().addAll(
                new HBox(5, new Label("Medication ID:"), idField),
                new HBox(5, new Label("Patient ID:"), pidField),
                new HBox(5, new Label("Name:"), nameField),
                new HBox(5, new Label("Dosage:"), doseField),
                new HBox(5, new Label("Frequency:"), freqField),
                updateBtn, msg
        );

        stage.setScene(new Scene(v, 420, 350));
        stage.setTitle("Update Medication");
        stage.show();
    }
}
