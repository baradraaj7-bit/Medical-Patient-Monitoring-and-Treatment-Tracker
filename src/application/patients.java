package application;

import java.io.File; 
import java.util.Scanner;

public class patients {
	private int Patient_ID;
	private String Name;
	private int Age;
	private String Condition;
	private DoublyLinkList<Treatments> Tretment;
	private DoublyLinkList<Medications> Medication;
	private DoublyLinkList<Symptom> Symptoms;
	
	
	public patients(int patient_ID, String name, int age, String condition, DoublyLinkList<Treatments> tretment,
			DoublyLinkList<Medications> medication, DoublyLinkList<Symptom> symptoms) {
		Patient_ID = patient_ID;
		Name = name;
		Age = age;
		Condition = condition;
		Tretment = tretment;
		Medication = medication;
		Symptoms = symptoms;
	}
	

	public int getPatient_ID() {
		return Patient_ID;
	}

	public void setPatient_ID(int patient_ID) {
		Patient_ID = patient_ID;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getAge() {
		return Age;
	}

	public void setAge(int age) {
		Age = age;
	}

	public String getCondition() {
		return Condition;
	}

	public void setCondition(String condition) {
		Condition = condition;
	}

	public DoublyLinkList<Treatments> getTretment() {
		return Tretment;
	}

	public void setTretment(DoublyLinkList<Treatments> tretment) {
		Tretment = tretment;
	}

	public DoublyLinkList<Medications> getMedication() {
		return Medication;
	}

	public void setMedication(DoublyLinkList<Medications> medication) {
		Medication = medication;
	}

	public DoublyLinkList<Symptom> getSymptoms() {
		return Symptoms;
	}

	public void setSymptoms(DoublyLinkList<Symptom> symptoms) {
		Symptoms = symptoms;
	}
	@Override
	public String toString() {
		return "patients [Patient_ID=" + Patient_ID + ", Name=" + Name + ", Age=" + Age + ", Condition=" + Condition
				+ ", Tretment=" + Tretment + ", Medication=" + Medication + ", Symptoms=" + Symptoms + "]";
	}
}
