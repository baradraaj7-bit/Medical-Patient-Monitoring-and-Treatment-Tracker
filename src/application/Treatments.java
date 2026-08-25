package application;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Scanner;

public class Treatments {
	private String Treatment_ID;
	private int Patient_ID;
	private String Type;
	private String Start_Date; 
	private String End_Date;
	
	public Treatments(String treatment_ID, int patient_ID, String type, String start_Date, String end_Date) {
		Treatment_ID = treatment_ID;
		Patient_ID = patient_ID;
		Type = type;
		Start_Date = start_Date;
		End_Date = end_Date;
	}
	

	public Treatments(String type) {
		Type = type;
	}


	public String getTreatment_ID() {
		return Treatment_ID;
	}


	public void setTreatment_ID(String treatment_ID) {
		Treatment_ID = treatment_ID;
	}


	public int getPatient_ID() {
		return Patient_ID;
	}


	public void setPatient_ID(int patient_ID) {
		Patient_ID = patient_ID;
	}


	public String getType() {
		return Type;
	}


	public void setType(String type) {
		Type = type;
	}


	public String getStart_Date() {
		return Start_Date;
	}


	public void setStart_Date(String start_Date) {
		Start_Date = start_Date;
	}


	public String getEnd_Date() {
		return End_Date;
	}


	public void setEnd_Date(String end_Date) {
		End_Date = end_Date;
	}
	
	@Override
	public String toString() {
		return "Treatments [Treatment_ID=" + Treatment_ID + ", Patient_ID=" + Patient_ID + ", Type=" + Type
				+ ", Start_Date=" + Start_Date + ", End_Date=" + End_Date + "]";
	}
}
 