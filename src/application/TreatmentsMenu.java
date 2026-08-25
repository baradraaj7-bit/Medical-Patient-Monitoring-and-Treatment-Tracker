package application;

import java.time.LocalDate;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TreatmentsMenu {
    TableView<Treatments> tableViewtreatments = new TableView<>();
    TreatmentsList tList=new TreatmentsList();
    KeySystem ks = new KeySystem();  
    ParentList pList;
     
    public TreatmentsMenu(ParentList pList) {
        this.pList = pList;
    }
	public void ShowTreatments() {
		Stage stage = new Stage();	
        VBox v1 = new VBox(10);
        
        Button read = new Button("Read Treatments");
        read.setOnAction(e->{
        	tList.treatments = new DoublyLinkList<>(); 
        	tList.readTreatments();
        	ks.patientswhithtreatments(pList.allPatients,tList.treatments);
        	refreshTreatmentTable();         
        });
        
        TableColumn<Treatments, String> Id = new TableColumn<>("Treatment ID");
        Id.setCellValueFactory(new PropertyValueFactory<>("Treatment_ID"));
        
        TableColumn<Treatments, Integer> Idp = new TableColumn<>("Patient ID");
        Idp.setCellValueFactory(new PropertyValueFactory<>("Patient_ID"));
        
        TableColumn<Treatments, String> Type = new TableColumn<>("Type");
        Type.setCellValueFactory(new PropertyValueFactory<>("Type"));

        TableColumn<Treatments, String> Start = new TableColumn<>("Start Date");
        Start.setCellValueFactory(new PropertyValueFactory<>("Start_Date"));

        TableColumn<Treatments, String> End = new TableColumn<>("End Date");
        End.setCellValueFactory(new PropertyValueFactory<>("End_Date"));

        tableViewtreatments.getColumns().addAll(Id, Idp,Type, Start, End);
        tableViewtreatments.setPrefWidth(400);
        tableViewtreatments.setPrefHeight(200);
        
        HBox h3 = new HBox(10);
        Button add = new Button("Add");
        add.setOnAction(e->{
        	showAddTreatmentWindow();
        });
        Button update = new Button("Update");
        update.setOnAction(e->{
        	 Treatments t = tableViewtreatments.getSelectionModel().getSelectedItem();
        	    if (t != null)
        	        showUpdateTreatmentWindow(t);
        });
        Button delete = new Button("Delete");
        delete.setOnAction(e->{
        	Treatments t = tableViewtreatments.getSelectionModel().getSelectedItem();
            if (t != null)
                deleteTreatmentById(t.getTreatment_ID());
        });
        Button back=new Button("Back");
    	back.setOnAction(e->{
    		stage.close();
    	});
        h3.getChildren().addAll(add, update, delete,back);
        
        ComboBox<String> sortBox = new ComboBox<>();
        sortBox.getItems().addAll("Type Asc", "Type Desc", "Start Date Asc", "Start Date Desc");

        sortBox.setOnAction(e -> {
            String choice = sortBox.getValue();

            switch(choice) {
                case "Type Asc":
                    tList.sortByName();
                    break;

                case "Type Desc":
                    tList.sortByName();
                    tList.reverseList(tList);  
                    break;

                case "Start Date Asc":
                    tList.sortByDate();
                    break;

                case "Start Date Desc":
                    tList.sortByDate();
                    tList.reverseList(tList);
                    break;
            }

            tableViewtreatments.getItems().clear();
            Node<Treatments> curr = tList.treatments.getHead();
            while(curr != null) {
                tableViewtreatments.getItems().add(curr.getDate());
                curr = curr.getNext();
            }
        });

        v1.getChildren().addAll(read,tableViewtreatments,h3,sortBox);
        Scene scene = new Scene(v1, 600, 400);
        stage.setScene(scene);
        stage.setMaximized(true); 
        stage.setTitle("Treatment Menu");
        stage.show();
	}
//// Opens a window to add a new Treatment and links it to the patient
	private void showAddTreatmentWindow() {
	    Stage stage = new Stage();
	    VBox v = new VBox(10);

	    TextField idField = new TextField(); 
	    TextField patientIdField = new TextField(); 
	    TextField typeField = new TextField(); 
	    DatePicker startDatePicker = new DatePicker(); 
	    DatePicker endDatePicker = new DatePicker();

	    Label msg = new Label(); 

	    HBox h1 = new HBox(5, new Label("Treatment ID:"), idField);
	    HBox h2 = new HBox(5, new Label("Patient ID:"), patientIdField);
	    HBox h3 = new HBox(5, new Label("Type:"), typeField);
	    HBox h4 = new HBox(5, new Label("Start Date:"), startDatePicker);
	    HBox h5 = new HBox(5, new Label("End Date:"), endDatePicker);

	    Button addBtn = new Button("Add");
	    addBtn.setOnAction(e -> {
	        try {
	            String id = idField.getText().trim();
	            String pidText = patientIdField.getText().trim();
	            String type = typeField.getText().trim();
	            String start = startDatePicker.getValue().toString();
	            String end = endDatePicker.getValue().toString();

	            if(id.isEmpty() || pidText.isEmpty() || type.isEmpty() || start.isEmpty() || end.isEmpty()) {
	                msg.setText("All fields are required!");
	                return;
	            }

	            int pid;
	            try {
	                pid = Integer.parseInt(pidText);
	            } catch (NumberFormatException ex) {
	                msg.setText("Patient ID must be a number!");
	                return;
	            }

	            patients targetPatient = null;
	            Node<patients> node = pList.allPatients.getHead();
	            while(node != null) {
	                if(node.getDate().getPatient_ID() == pid) {
	                    targetPatient = node.getDate();
	                    break;
	                }
	                node = node.getNext();
	            }

	            if(targetPatient == null) {
	                msg.setText("Patient ID not found!");
	                return;
	            }

	            if(tList.treatments == null) {
	                tList.treatments = new DoublyLinkList<>();
	            }

	            Treatments t = new Treatments(id, pid, type, start, end);
	            tList.addTreatments(t, tList.treatments.length);
	            ks.patientswhithtreatments(pList.allPatients, tList.treatments);
	            refreshTreatmentTable();
	            stage.close();

	        } catch (Exception ex) {
	            msg.setText("An error occurred!");
	        }
	    });

	    HBox btn = new HBox(10, addBtn);
	    v.getChildren().addAll(h1, h2, h3, h4, h5, btn, msg);

	    Scene scene = new Scene(v, 400, 300);
	    stage.setScene(scene);
	    stage.setTitle("Add Treatment");
	    stage.setMaximized(true); 
	    stage.show();
	}
//// Opens a window to update the selected Treatment
	private void showUpdateTreatmentWindow(Treatments t) {
	    if (t == null) return;

	    Stage stage = new Stage();
	    VBox v = new VBox(10);

	    TextField idField = new TextField(t.getTreatment_ID());
	    HBox h1 = new HBox(5, new Label("Treatment ID:"), idField);

	    TextField patientIdField = new TextField(String.valueOf(t.getPatient_ID()));
	    HBox h2 = new HBox(5, new Label("Patient ID:"), patientIdField);

	    TextField typeField = new TextField(t.getType());
	    HBox h3 = new HBox(5, new Label("Type:"), typeField);

	    DatePicker startDatePicker = new DatePicker(LocalDate.parse(t.getStart_Date()));
	    HBox h4 = new HBox(5, new Label("Start Date:"), startDatePicker);

	    DatePicker endDatePicker = new DatePicker(LocalDate.parse(t.getEnd_Date()));
	    HBox h5 = new HBox(5, new Label("End Date:"), endDatePicker);

	    Label msg = new Label();

	    Button updateBtn = new Button("Update");
	    updateBtn.setOnAction(e -> {
	        try {
	            String id = idField.getText();
	            int pid = Integer.parseInt(patientIdField.getText());
	            String type = typeField.getText();
	            String start = startDatePicker.getValue().toString();
	            String end = endDatePicker.getValue().toString();

	            Treatments newT = new Treatments(id, pid, type, start, end);

	            tList.updateTreatments(t.getTreatment_ID(), newT);
	            ks.patientswhithtreatments(pList.allPatients, tList.treatments);
	            refreshTreatmentTable();
	            stage.close();

	        } catch (Exception ex) {
	            msg.setText("Invalid Input!");
	        }
	    });

	    HBox btn = new HBox(10, updateBtn);
	    v.getChildren().addAll(h1, h2, h3, h4, h5, btn, msg);

	    Scene sc = new Scene(v, 400, 300);
	    stage.setScene(sc);
	    stage.setTitle("Update Treatment");
	    stage.setMaximized(true); 
	    stage.show();
	}

	private void deleteTreatmentById(String id) {
	    if (tList.treatments.length == 0) return;

	    tList.deleteTreatments(id);
        ks.patientswhithtreatments(pList.allPatients,tList.treatments);
	    refreshTreatmentTable();
	}	
	private void refreshTreatmentTable() {
	    tableViewtreatments.getItems().clear();
	    Node<Treatments> curr = tList.treatments.getHead();
	    while (curr != null) {
	        tableViewtreatments.getItems().add(curr.getDate());
	        curr = curr.getNext();
	    }
	}

}
