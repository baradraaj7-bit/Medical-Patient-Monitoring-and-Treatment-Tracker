package application;

public class Medications {
	private String Medication_ID;
	  private int Patient_ID;
	  private String Name;
	  private String Dosage;
	  private String Frequency;
	  

	public Medications(String medication_ID, int patient_ID, String name, String dosage, String frequency) {
		Medication_ID = medication_ID;
		Patient_ID = patient_ID;
		Name = name;
		Dosage = dosage;
		Frequency = frequency;
	}
	public Medications(String name) {
	    this.Name = name;
	}

	public String getMedication_ID() {
		return Medication_ID;
	}

	public void setMedication_ID(String medication_ID) {
		Medication_ID = medication_ID;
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

	public String getDosage() {
		return Dosage;
	}

	public void setDosage(String dosage) {
		Dosage = dosage;
	}

	public String getFrequency() {
		return Frequency;
	}

	public void setFrequency(String frequency) {
		Frequency = frequency;
	}

	@Override
	public String toString() {
		return "Medications [Medication_ID=" + Medication_ID + ", Patient_ID=" + Patient_ID + ", Name=" + Name + ", Dosage="
				+ Dosage + ", Frequency=" + Frequency + "]";
	}

	
}
