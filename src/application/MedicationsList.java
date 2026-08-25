package application;

import java.io.File;
import java.util.Scanner;

public class MedicationsList {
	
	DoublyLinkList<Medications> medications  = new DoublyLinkList<>();

	public void readMedications(){
	    try {
	        File f1 = new File("medications.txt");
	        Scanner inp = new Scanner(f1);

	        while (inp.hasNextLine()) {
	            String line = inp.nextLine();
	            int first = line.indexOf(',');
	            int second = line.indexOf(',', first + 1);
	            int third = line.indexOf(',', second + 1);
	            int forth=line.indexOf(',',third+1);

	            String Medication_ID =line.substring(0, first).trim();         
	            int Patient_ID =Integer.parseInt(line.substring(first + 1, second).trim());
	            String  Name =line.substring(second + 1, third).trim();
	            String Dosage = line.substring(third + 1,forth).trim();
	            String Frequency=line.substring(forth+1).trim();

	            Medications m=new Medications(Medication_ID, Patient_ID, Name, Dosage, Frequency);
	            medications.addLast(m);
	            
	            ParentList pL=new ParentList();
                patients p =pL.showPatients(Patient_ID);
                if(p != null) {
                    p.getMedication().addLast(m);
                }
            }


	        inp.close();

	    } catch (Exception e) {
	        System.out.println(e.getMessage());
	    }
	}
	 public void addMedications(Medications m, int index) {
	        Node<Medications> newNode = new Node<>(m);

	        if (medications.isEmpty()) {
	            medications.setHead(newNode);
	            medications.setTail(newNode);
	        } 
	        else if (index == 0) {  
	            newNode.setNext(medications.getHead());
	            medications.getHead().setPrev(newNode);
	            medications.setHead(newNode);
	        } 
	        else if (index == medications.length) { 
	            newNode.setPrev(medications.getTail());
	            medications.getTail().setNext(newNode);
	            medications.setTail(newNode);
	        } 
	        else {
	            Node<Medications> ptr = medications.getHead();
	            for (int i = 0; i < index - 1; i++) {
	                ptr = ptr.getNext();
	            }

	            newNode.setNext(ptr.getNext());
	            newNode.setPrev(ptr);
	            ptr.getNext().setPrev(newNode);
	            ptr.setNext(newNode);
	        }
	        medications.length++;
	    }
	 public void updateMedications(String Medication_ID, Medications newData) {
	        Node<Medications> ptr = medications.getHead();

	        while (ptr != null) {
	            if (ptr.getDate().getMedication_ID().equals(Medication_ID)) {
	                ptr.getDate().setMedication_ID(newData.getMedication_ID());
	                ptr.getDate().setPatient_ID(newData.getPatient_ID());
	                ptr.getDate().setName(newData.getName());
	                ptr.getDate().setDosage(newData.getDosage());
	                ptr.getDate().setFrequency(newData.getFrequency());
	                return;
	            }
	            ptr = ptr.getNext();
	        }
	    }
	 public void deleteMedications(String Medication_ID) {
	        if (medications.isEmpty()) {
	            System.out.println("List is empty");
	            return;
	        }

	        if (medications.getHead().getDate().getMedication_ID().equals(Medication_ID)) {
	            medications.removeFirst();
	            return;
	        }

	        if (medications.getTail().getDate().getMedication_ID().equals(Medication_ID)) {
	            medications.removeLast();
	            return;
	        }

	        Node<Medications> ptr = medications.getHead().getNext();
	        while (ptr != null) {
	            if (ptr.getDate().getMedication_ID().equals(Medication_ID)) {
	                Node<Medications> prev = ptr.getPrev();
	                Node<Medications> next = ptr.getNext();

	                if (prev != null) prev.setNext(next);
	                if (next != null) next.setPrev(prev);

	                medications.length--;
	                return;
	            }
	            ptr = ptr.getNext();
	        }
	    }
	// Sort medications by name (ascending or descending)
	 public void sortByName() {
	        Node<Medications> curr = medications.getHead();

	        while (curr != null) {
	            Node<Medications> ptr = curr.getNext();
	            while (ptr != null) {

	                String name1 = curr.getDate().getName().toLowerCase();
	                String name2 = ptr.getDate().getName().toLowerCase();

	                if (name1.compareTo(name2) > 0) {
	                    Medications temp = curr.getDate();
	                    curr.setDate(ptr.getDate());
	                    ptr.setDate(temp);
	                }

	                ptr = ptr.getNext();
	            }
	            curr = curr.getNext();
	        }
	    }
	
	 public Medications nextMedications() {
			Node<Medications> curr =medications.getHead();
		        if (curr != null) {
		            if (curr.getNext() != null) {
		                curr = curr.getNext();
		                return curr.getDate();
		            } else {
		                return curr.getDate(); 
		            }
		        } else {
		            return null;
		        }
		    }
		 public Medications previousMedications() {
				Node<Medications> curr =medications.getTail();
		        if (curr != null) {
		            if (curr.getPrev() != null) {
		                curr = curr.getPrev();
		                return curr.getDate();
		            } else {
		                return curr.getDate();
		            }
		        } else {
		            return null;
		        }
		    }
		 public void reverseList(MedicationsList list) {
		        Node<Medications> curr = list.medications.getHead();
		        Node<Medications> prev = null;
		        Node<Medications> next = null;

		        while (curr != null) {
		            next = curr.getNext();
		            curr.setNext(prev);
		            curr.setPrev(next);
		            prev = curr;
		            curr = next;
		        }

		        Node<Medications> oldHead = list.medications.getHead();
		        list.medications.setHead(list.medications.getTail());
		        list.medications.setTail(oldHead);
		    }
}



