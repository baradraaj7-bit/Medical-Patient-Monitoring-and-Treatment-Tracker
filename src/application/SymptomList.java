package application;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Scanner;

public class SymptomList {
	
	DoublyLinkList<Symptom> allSymptom=new DoublyLinkList<Symptom>();
	public void readSymptomsFromFile() {
	    try {
	        File f1 = new File("symptoms.txt");
	        Scanner inp = new Scanner(f1);

	        while (inp.hasNextLine()) {
	            String line = inp.nextLine();

	            int comma = line.indexOf(','); 

	            if (comma != -1) {
	                String description = line.substring(0, comma).trim();
	                String date = line.substring(comma + 1).trim();

	                Symptom s = new Symptom(description, date);
	                addSymptom(s, allSymptom.length); 
	            }
	        }

	        inp.close();

	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}

	
	public void addSymptom(Symptom s,int index) {
		Node<Symptom>newNode=new Node<>(s);
		 if (allSymptom.isEmpty()) {
			 allSymptom.setHead(newNode);
			 allSymptom.setTail(newNode);
		    }
		 else if(index==0) {
			newNode.setNext(allSymptom.getHead());
			allSymptom.getHead().setPrev(newNode);
			allSymptom.setHead(newNode);
		}
		else if(index==allSymptom.length) {
			newNode.setPrev(allSymptom.getTail());
			allSymptom.getTail().setNext(newNode);
			allSymptom.setTail(newNode);
		}
		else {
			Node<Symptom>ptr=allSymptom.getHead();
			for(int i=0;i<index-1;i++) {
				ptr=ptr.getNext();
			}
				newNode.setNext(ptr.getNext());
				 newNode.setPrev(ptr);
			        ptr.getNext().setPrev(newNode);
			        ptr.setNext(newNode);		
		}
		 allSymptom.length++;
	}
	 public void deleteSymptom(String Symptom_Description) {
		 if (allSymptom.isEmpty()) {
		      System.out.print("the list is empty");
		      return ;
	}
		 
		 
		 else if(allSymptom.getHead().getDate().getSymptom_Description().equals(Symptom_Description)) {
			 Symptom s = allSymptom.getHead().getDate();
			 allSymptom.removeFirst();
			 return;
		 }
		 else if(allSymptom.getTail().getDate().getSymptom_Description().equals(Symptom_Description)) {
			 Symptom s = allSymptom.getHead().getDate();
			 allSymptom.removeLast();
			 return;
		 }
		 else {
			 Node<Symptom> ptr = allSymptom.getHead().getNext();

			    while (ptr != null) {
			        if (ptr.getDate().getDate_Recorded().equals(Symptom_Description)) {
			        	Symptom s = ptr.getDate();
			            Node<Symptom> prev = ptr.getPrev();
			            Node<Symptom> next = ptr.getNext();
			            if (prev != null) prev.setNext(next);
			            if (next != null) next.setPrev(prev);

			            allSymptom.length--;
			            return;
			        }
			        ptr = ptr.getNext();
			    }
		 }
	}
	 public void veiwSymptom() {
		 Node<Symptom> curr = allSymptom.getHead();
		 while(curr !=null) {
			 System.out.print(curr.getDate());
			 curr=curr.getNext();
		 }
	 }
}

 class Symptom {
	private String Symptom_Description;
	private String  Date_Recorded;
	public Symptom(String symptom_Description, String date_Recorded) {
		super();
		Symptom_Description = symptom_Description;
		Date_Recorded = date_Recorded;
	}
	public String getSymptom_Description() {
		return Symptom_Description;
	}
	public void setSymptom_Description(String symptom_Description) {
		Symptom_Description = symptom_Description;
	}
	public String getDate_Recorded() {
		return Date_Recorded;
	}
	public void setDate_Recorded(String date_Recorded) {
		Date_Recorded = date_Recorded;
	}
	@Override
	public String toString() {
		return "Symptom [Symptom_Description=" + Symptom_Description + ", Date_Recorded=" + Date_Recorded + "]";
	}   
	

}

