package application;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PatientMenu {
	private ParentList pList=new ParentList();
	private int curr=0;
    TableView<patients> tableViewpatients = new TableView<>();
    TableView<Medications> tableViewMedications = new TableView<>();
    TableView<Treatments> tableViewtreatments = new TableView<>();
	KeySystem k=new KeySystem();
	TreatmentsList t=new TreatmentsList();
	MedicationsList m=new MedicationsList();
	SymptomList s=new SymptomList();
	public ParentList getParentList() {
	    return pList;
	}

	public void showPatien() {
		Stage stage = new Stage();	
        VBox v1 = new VBox(10);
        
        HBox h1 = new HBox(10);
        Button read = new Button("Read Patients");
        read.setOnAction(e->{
        	pList.readpatients();
        	t.readTreatments();
        	m.readMedications();
        	s.readSymptomsFromFile();
        	curr=0;
        	 k.patientswhithtreatments(pList.allPatients,t.treatments);
             k.patientswhithMedications(pList.allPatients, m.medications);
             showCurrentPatient(curr);

        });
        Button search = new Button("Search");
        TextField searchField = new TextField();
        searchField.setPromptText("Enter ID or Name");
        searchField.setPrefWidth(150);
        search.setOnAction(e -> {
        	String input = searchField.getText();
            if (input == null || input.isEmpty()) {
                return; 
            }

            patients result = null;
            if (input.matches("\\d+")) {
                int id = Integer.parseInt(input);
                result = pList.searchPatient(id, null);
            } else {
                result = pList.searchPatient(-1, input);
            }

            if (result != null) {
                curr = pList.getIndex(result); 
                showCurrentPatient(curr);
            } else {
                System.out.println("Patient not found");
            }
        });
        h1.getChildren().addAll(read,searchField ,search);
        
        
        HBox hbox2 = new HBox(10);

        Button prev = new Button("Previous");
        prev.setOnAction(e->{
        	if(curr>0) {
        		curr--;
            	 showCurrentPatient(curr);
        	}
        });
        Button next = new Button("Next");
        next.setOnAction(e->{
        	if(curr<pList.contParet()-1) {
        		curr++;
            	 showCurrentPatient(curr);

        	}
        });
        TableColumn<patients, Integer> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("Patient_ID"));

        TableColumn<patients, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("Name"));

        TableColumn<patients, Integer> ageCol = new TableColumn<>("Age");
        ageCol.setCellValueFactory(new PropertyValueFactory<>("Age"));

        TableColumn<patients, String> condCol = new TableColumn<>("Condition");
        condCol.setCellValueFactory(new PropertyValueFactory<>("Condition"));

        tableViewpatients.getColumns().addAll(idCol, nameCol, ageCol, condCol);
        hbox2.getChildren().addAll(prev, tableViewpatients, next); 
        tableViewpatients.setPrefWidth(500);
        tableViewpatients.setPrefHeight(300);
        hbox2.setAlignment(Pos.CENTER);
    
        TableColumn<Treatments, String> Id = new TableColumn<>("Treatment ID");
        Id.setCellValueFactory(new PropertyValueFactory<>("Treatment_ID"));

        TableColumn<Treatments, String> Type = new TableColumn<>("Type");
        Type.setCellValueFactory(new PropertyValueFactory<>("Type"));

        TableColumn<Treatments, String> Start = new TableColumn<>("Start Date");
        Start.setCellValueFactory(new PropertyValueFactory<>("Start_Date"));

        TableColumn<Treatments, String> End = new TableColumn<>("End Date");
        End.setCellValueFactory(new PropertyValueFactory<>("End_Date"));

        tableViewtreatments.getColumns().addAll(Id, Type, Start, End);
        tableViewtreatments.setPrefWidth(400);
        tableViewtreatments.setPrefHeight(200);
        

        TableColumn<Medications, String> mId = new TableColumn<>("Medication ID");
        mId.setCellValueFactory(new PropertyValueFactory<>("Medication_ID"));

        TableColumn<Medications, String> mName = new TableColumn<>("Name");
        mName.setCellValueFactory(new PropertyValueFactory<>("Name"));

        TableColumn<Medications, String> mDosage = new TableColumn<>("Dosage");
        mDosage.setCellValueFactory(new PropertyValueFactory<>("Dosage"));

        TableColumn<Medications, String> mFrequency = new TableColumn<>("Frequency");
        mFrequency.setCellValueFactory(new PropertyValueFactory<>("Frequency"));

        tableViewMedications.getColumns().addAll(mId, mName, mDosage, mFrequency);
        tableViewMedications.setPrefWidth(400);
        tableViewMedications.setPrefHeight(200);
        
        
        
        HBox hbox3 = new HBox(10);
        Button add = new Button("Add");
        add.setOnAction(e->{
        	showAddWindow();
        });
        Button update = new Button("Update");
        update.setOnAction(e->{
        	showUpdateWindow();
        });
        TextField deleteField = new TextField();
        deleteField.setPromptText("Enter ID to delete");
        deleteField.setPrefWidth(120);
        Button delete = new Button("Delete");
        delete.setOnAction(e->{
        	 try {
        	        int id = Integer.parseInt(deleteField.getText());
        	        deleteById(id);
        	        deleteField.clear();
        	    } catch (Exception ex) {
        	        System.out.println("Invalid ID");
        	    }
        });
        Button back=new Button("Back");
    	back.setOnAction(e->{
    		stage.close();
    	});
        hbox3.getChildren().addAll(add, update,deleteField,delete,back);
        
        
        v1.getChildren().addAll(h1, hbox2, hbox3,tableViewtreatments,tableViewMedications);
        Scene scene = new Scene(v1, 600, 400);
        stage.setScene(scene);
        stage.setMaximized(true); 
        stage.setTitle("patients Menu");
        stage.show();
	
	}//display patient, their treatments, medications
	private void showCurrentPatient(int index) {
	    patients p = pList.showPatients(index);
	    if (p == null) return;
	    tableViewpatients.getItems().clear();
	    tableViewpatients.getItems().add(p);

	    // عرض العلاجات
	    tableViewtreatments.getItems().clear();
	    Node<Treatments> tNode = p.getTretment().getHead();
	    while (tNode != null) {
	        tableViewtreatments.getItems().add(tNode.getDate());
	        tNode = tNode.getNext();
	    }

	    // عرض الأدوية
	    tableViewMedications.getItems().clear();
	    Node<Medications> mNode = p.getMedication().getHead();
	    while (mNode != null) {
	        tableViewMedications.getItems().add(mNode.getDate());
	        mNode = mNode.getNext();
	    }
	
	}//open window to add new patient
	private void showAddWindow() {

	    Stage stage = new Stage();
	    VBox v = new VBox(15);

	    TextField idField = new TextField();
	    HBox h1 = new HBox(5, new Label("Patient ID:"), idField);

	    TextField nameField = new TextField();
	    HBox h2 = new HBox(5, new Label("Name:"), nameField);

	    TextField ageField = new TextField();
	    HBox h3 = new HBox(5, new Label("Age:"), ageField);

	    TextField condField = new TextField();
	    HBox h4 = new HBox(5, new Label("Condition:"), condField);

	    Label msg = new Label();

	    Button add = new Button("Add");
	    add.setOnAction(e -> {

	        try {
	            int id = Integer.parseInt(idField.getText());
	            int age = Integer.parseInt(ageField.getText());
	            String name = nameField.getText();
	            String cond = condField.getText();

	            patients p = new patients(id,name,age,cond,new DoublyLinkList<>(),new DoublyLinkList<>(),new DoublyLinkList<>());

	            pList.addPatient(p, pList.contParet());

	            curr = pList.contParet() - 1;  
	            showCurrentPatient(curr);

	            stage.close();

	        } catch (Exception ex) {
	            msg.setText("Invalid Input!");
	        }

	    });

	    HBox btn = new HBox(10, add);
	    v.getChildren().addAll(h1, h2, h3, h4, btn, msg);

	    Scene sc = new Scene(v, 350, 300);
	    stage.setScene(sc);
	    stage.setTitle("Add Patient");
	    stage.setMaximized(true);
	    stage.show();
	}//open window to update selected patient
	private void showUpdateWindow() {

	    patients p = pList.showPatients(curr);
	    if (p == null)
	    	return;

	    Stage stage = new Stage();
	    VBox v = new VBox(15);

	    TextField idField = new TextField(String.valueOf(p.getPatient_ID()));
	    HBox h1 = new HBox(5, new Label("Patient ID:"), idField);

	    TextField nameField = new TextField(p.getName());
	    HBox h2 = new HBox(5, new Label("Name:"), nameField);

	    TextField ageField = new TextField(String.valueOf(p.getAge()));
	    HBox h3 = new HBox(5, new Label("Age:"), ageField);

	    TextField condField = new TextField(p.getCondition());
	    HBox h4 = new HBox(5, new Label("Condition:"), condField);

	    Label msg = new Label();

	    Button updateBtn = new Button("Update");
	    updateBtn.setOnAction(e -> {

	        try {
	            p.setPatient_ID(Integer.parseInt(idField.getText()));
	            p.setName(nameField.getText());
	            p.setAge(Integer.parseInt(ageField.getText()));
	            p.setCondition(condField.getText());

	            showCurrentPatient(curr); 
	            stage.close();

	        } catch (Exception ex) {
	            msg.setText("Invalid Input!");
	        }

	    });

	    HBox btn = new HBox(10, updateBtn);
	    v.getChildren().addAll(h1, h2, h3, h4, btn, msg);

	    Scene sc = new Scene(v, 350, 300);
	    stage.setScene(sc);
	    stage.setTitle("Update Patient");
	    stage.setMaximized(true); 
	    stage.show();
	}
	private void deleteById(int id) {

	    if (pList.contParet() == 0) {
	        return;
	    }
	    pList.deletePatient(id);

	    if (pList.contParet() == 0) {
	        tableViewpatients.getItems().clear();
	        tableViewtreatments.getItems().clear();
	        tableViewMedications.getItems().clear();
	        return;
	    }

	    curr = 0;
	    showCurrentPatient(curr);
	}
}	
