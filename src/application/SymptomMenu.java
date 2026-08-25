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

public class SymptomMenu {
	 TableView<Symptom> tableViewSymptom = new TableView<>();
	    SymptomList sList = new SymptomList();

	    public void showSymptomMenu() {
	        Stage stage = new Stage();    
	        VBox v1 = new VBox(10);

	        Button read = new Button("Read Symptoms");
	        read.setOnAction(e -> {
	            sList.readSymptomsFromFile(); 
	            tableViewSymptom.getItems().clear();
	            readTable();
	        });

	        TableColumn<Symptom, String> descCol = new TableColumn<>("Description");
	        descCol.setCellValueFactory(new PropertyValueFactory<>("Symptom_Description"));

	        TableColumn<Symptom, String> dateCol = new TableColumn<>("Date Recorded");
	        dateCol.setCellValueFactory(new PropertyValueFactory<>("Date_Recorded"));

	        tableViewSymptom.getColumns().addAll(descCol, dateCol);

	        HBox h3 = new HBox(10);
	        Button add = new Button("Add");
	        add.setOnAction(e -> showAddSymptomWindow());

	        Button delete = new Button("Delete");
	        delete.setOnAction(e -> deleteSymptom());

	        Button view = new Button("View");
	        view.setOnAction(e -> readTable());

	        Button back = new Button("Back");
	        back.setOnAction(e -> stage.close());

	        h3.getChildren().addAll(add, delete, view, back);

	        v1.getChildren().addAll(read, tableViewSymptom, h3);
	        Scene scene = new Scene(v1, 600, 400);
	        stage.setScene(scene);
	        stage.setTitle("Symptom Manager");
	        stage.setMaximized(true);
	        stage.show();
	    }

	    private void showAddSymptomWindow() {
	        Stage stage = new Stage();
	        VBox v = new VBox(10);

	        TextField descField = new TextField();
	        HBox h1 = new HBox(5, new Label("Description:"), descField);

	        TextField dateField = new TextField();
	        HBox h2 = new HBox(5, new Label("Date (YYYY-MM-DD):"), dateField);

	        Button addBtn = new Button("Add");
	        addBtn.setOnAction(e -> {
	            String desc = descField.getText().trim();
	            String date = dateField.getText().trim();

	            Symptom s = new Symptom(desc, date);
	            sList.addSymptom(s, sList.allSymptom.length); 
	            refreshSymptomTable();
	            stage.close();
	        });

	        v.getChildren().addAll(h1, h2, addBtn);
	        Scene scene = new Scene(v, 350, 200);
	        stage.setScene(scene);
	        stage.setTitle("Add Symptom");
	        stage.setMaximized(true); 
	        stage.show();
	    }

	    private void deleteSymptom() {
	        Symptom selected = tableViewSymptom.getSelectionModel().getSelectedItem();
	        if (selected != null) {
	            sList.deleteSymptom(selected.getSymptom_Description());
	            refreshSymptomTable();
	        }
	    }

	    private void readTable() {
	        tableViewSymptom.getItems().clear();
	        Node<Symptom> ptr = sList.allSymptom.getHead();
	        while (ptr != null) {
	            tableViewSymptom.getItems().add(ptr.getDate());
	            ptr = ptr.getNext();
	        }
	    }

	    private void refreshSymptomTable() {
	        readTable();
	    }
}
