package application;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CanditionMenu {
	TableView<conditions> tableViewCanditio = new TableView<>();
	conditionsList cList =new conditionsList();
	// This method shows the main window for conditions
	public void ShowCandition() {
		Stage stage = new Stage();	
        VBox v1 = new VBox(10);
        
        Button read = new Button("Read Condition");
        read.setOnAction(e->{
        	cList.readCondition();
        	tableViewCanditio.getItems().clear();
        	readTable();
        });
        
        TableColumn<conditions, String> name = new TableColumn<>("Condition Name");
        name.setCellValueFactory(new PropertyValueFactory<>("ConditionName"));
        
        TableColumn<conditions, String> tCount = new TableColumn<>("Treatments Count");
        tCount.setCellValueFactory(new PropertyValueFactory<>("treatmentsList"));

        TableColumn<conditions, String> mCount = new TableColumn<>("Medications Count");
        mCount.setCellValueFactory(new PropertyValueFactory<>("medicationsList"));

        tableViewCanditio.getColumns().addAll(name, tCount, mCount);
      
        
        HBox h3 = new HBox(10);
        Button add = new Button("Add");
        add.setOnAction(e->{
        	showAddConditionWindow();
        });
        Button update = new Button("Update");
        update.setOnAction(e->{
        	conditions selected = tableViewCanditio.getSelectionModel().getSelectedItem();
            showUpdateConditionWindow(selected);
        });
        Button delete = new Button("Delete");
        delete.setOnAction(e->{
        	deleteCondition();
        });
        Button back=new Button("Back");
    	back.setOnAction(e->{
    		stage.close();
    	});
        h3.getChildren().addAll(add, update, delete,back);
        
        v1.getChildren().addAll(read,tableViewCanditio,h3);
        Scene scene = new Scene(v1, 600, 400);
        stage.setScene(scene);
        stage.setTitle("Condition Menu");
        stage.setMaximized(true); 
        stage.show();
	}
	// This method adds a new condition
	private void showAddConditionWindow() {
	    Stage stage = new Stage();
	    VBox v = new VBox(10);

	    TextField nameField = new TextField();
	    HBox h1 = new HBox(5, new Label("Condition Name:"), nameField);

	    TextField treatments = new TextField();
	    HBox h2 = new HBox(5, new Label("Treatments (comma):"), treatments);

	    TextField medic = new TextField();
	    HBox h3 = new HBox(5, new Label("Medications (comma):"), medic);
	    
	    Button addBtn = new Button("Add");
	    addBtn.setOnAction(e -> {
	        String name = nameField.getText().trim();
	        String t = treatments.getText().trim();
	        String m = medic.getText().trim();

	        DoublyLinkList<Treatments> TList = cList.readTreatments(t);
	        DoublyLinkList<Medications> MList = cList.readMedications(m);

	        conditions newC = new conditions(name, TList, MList);

	        cList.addCondition(newC, 0); 
	        refreshConditionTable();
	        stage.close();
	    });

	    v.getChildren().addAll(h1, h2, h3, addBtn);

	    Scene scene = new Scene(v, 350, 250);
	    stage.setScene(scene);
	    stage.setTitle("Add Condition");
	    stage.setMaximized(true);
	    stage.show();
	    
	}
	// This method updates the selected condition
	private void showUpdateConditionWindow(conditions c) {
	    if (c == null)
	    	return;

	    Stage stage = new Stage();
	    VBox v = new VBox(10);

	    TextField nameField = new TextField(c.getConditionName());
	    HBox h1 = new HBox(5, new Label("Condition Name:"), nameField);

	    TextField treatmentsField = new TextField(c.getTreatmentsList());
	    HBox h2 = new HBox(5, new Label("Treatments:"), treatmentsField);

	    TextField medsField = new TextField(c.getMedicationsList());
	    HBox h3 = new HBox(5, new Label("Medications:"), medsField);

	    Label msg = new Label();

	    Button updateBtn = new Button("Update");
	    updateBtn.setOnAction(e -> {
	        try {
	            String name = nameField.getText().trim();
	            String t = treatmentsField.getText().trim();
	            String m = medsField.getText().trim();

	            DoublyLinkList<Treatments> Tlist = cList.readTreatments(t);
	            DoublyLinkList<Medications> Mlist = cList.readMedications(m);

	            conditions newC = new conditions(name, Tlist, Mlist);

	            cList.updateCondition(c.getConditionName(), newC);

	            refreshConditionTable();
	            stage.close();

	        } catch (Exception ex) {
	            msg.setText("Invalid Input!");
	        }
	    });

	    v.getChildren().addAll(h1, h2, h3, updateBtn, msg);

	    Scene scene = new Scene(v, 350, 250);
	    stage.setScene(scene);
	    stage.setTitle("Update Condition");
	    stage.setMaximized(true); 
	    stage.show();
	}
	
	private void deleteCondition() {
	    conditions selected = tableViewCanditio.getSelectionModel().getSelectedItem();

	    if (selected == null) return;

	    cList.deleteCondition(selected.getConditionName());

	    refreshConditionTable();
	}

	
	
	 private void readTable() {
	        Node<conditions> ptr = cList.allConditions.getHead();

	        while (ptr != null) {
	            tableViewCanditio.getItems().add(ptr.getDate());
	            ptr = ptr.getNext();
	        }
	    }
	// This method refreshes the table
	 private void refreshConditionTable() {
		    tableViewCanditio.getItems().clear();
		    Node<conditions> ptr = cList.allConditions.getHead();

		    while (ptr != null) {
		        tableViewCanditio.getItems().add(ptr.getDate());
		        ptr = ptr.getNext();
		    }
		}
}
