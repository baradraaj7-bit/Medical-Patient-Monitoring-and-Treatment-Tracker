package application;

import java.io.File;
import java.util.Scanner;

public class conditions{

    private String ConditionName;
    private DoublyLinkList<Treatments> Tretment;
    private DoublyLinkList<Medications> Medication;
    

	public conditions(String conditionName, DoublyLinkList<Treatments> tretment,DoublyLinkList<Medications> medication) {
		ConditionName = conditionName;
		Tretment = tretment;
		Medication = medication;
	}

	public String getConditionName() {
		return ConditionName;
	}

	public void setConditionName(String conditionName) {
		ConditionName = conditionName;
	}

	public void setTretment(DoublyLinkList<Treatments> tretment) {
		Tretment = tretment;
	}

	public DoublyLinkList<Treatments> getTretment() {
		return Tretment;
	}


	public DoublyLinkList<Medications> getMedication() {
		return Medication;
	}

	public String getTreatmentsList() {
	    if (Tretment == null || Tretment.isEmpty())
	        return "";

	    String result = "";
	    Node<Treatments> ptr = Tretment.getHead();

	    for (int i = 0; i < Tretment.length; i++) {
	        result += ptr.getDate().getType();
	        if (i < Tretment.length - 1) {
	            result += ", ";
	        }
	        ptr = ptr.getNext();
	    }

	    return result;
	}
	public String getMedicationsList() {
	    if (Medication == null || Medication.isEmpty()) return "";

	    String result = "";
	    Node<Medications> ptr = Medication.getHead();

	    for (int i = 0; i < Medication.length; i++) {
	        result += ptr.getDate().getName(); 
	        if (i < Medication.length - 1) {
	            result += ", ";
	        }
	        ptr = ptr.getNext();
	    }

	    return result;
	}


	public void setMedication(DoublyLinkList<Medications> medication) {
		Medication = medication;
	}
	
	@Override
	public String toString() {
		return "conditions [ConditionName=" + ConditionName + ", Tretment=" + Tretment + ", Medication=" + Medication
				+ "]";
	}   
}
