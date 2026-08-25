package application;

import java.io.File;
import java.util.Scanner;

public class ParentList {
	 DoublyLinkList<patients> allPatients = new DoublyLinkList<>();
	// Read patients from file "patients.txt" and add to the list
	 public void readpatients(){
	        try {
	            File f1 = new File("patients.txt");
	            Scanner inp = new Scanner(f1);

	            while (inp.hasNextLine()) {
	                String line = inp.nextLine();
	                int first = line.indexOf(',');
	                int second = line.indexOf(',', first + 1);
	                int third = line.indexOf(',', second + 1);

	                int Patient_ID = Integer.parseInt(line.substring(0, first).trim());
	                String Name = line.substring(first + 1, second).trim();
	                int Age = Integer.parseInt(line.substring(second + 1, third).trim());
	                String Condition = line.substring(third + 1).trim();

	                patients p = new patients(Patient_ID, Name, Age, Condition,new DoublyLinkList<>(), new DoublyLinkList<>(), new DoublyLinkList<>());

	                allPatients.addLast(p);
	               

	            }

	            inp.close();

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	// Add a patient at a specific position in the list
	 public void addPatient(patients p,int index) {
			Node<patients>newNode=new Node<>(p);
			 if (allPatients.isEmpty()) {
			        allPatients.setHead(newNode);
			        allPatients.setTail(newNode);
			    }
			 else if(index==0) {
				newNode.setNext(allPatients.getHead());
				allPatients.getHead().setPrev(newNode);
				allPatients.setHead(newNode);
			}
			else if(index==allPatients.length) {
				newNode.setPrev(allPatients.getTail());
			    allPatients.getTail().setNext(newNode);
			    allPatients.setTail(newNode);
			}
			else {
				Node<patients>ptr=allPatients.getHead();
				for(int i=0;i<index-1;i++) {
					ptr=ptr.getNext();
				}
					newNode.setNext(ptr.getNext());
					 newNode.setPrev(ptr);
				        ptr.getNext().setPrev(newNode);
				        ptr.setNext(newNode);		
			}
			allPatients.length++;
		}
	// Update a patient's information by ID
	 public void updatePatient(int id, patients newData) {
			Node<patients> ptr = allPatients.getHead();
		    while (ptr != null) {
		    	if(ptr.getDate().getPatient_ID() == id) {
		    		ptr.getDate().setPatient_ID(newData.getPatient_ID()); 
		    		ptr.getDate().setName(newData.getName());
		    		ptr.getDate().setAge(newData.getAge()); 
		    		ptr.getDate().setCondition(newData.getCondition());
		    		ptr.getDate().setTretment(newData.getTretment());
		    		ptr.getDate().setMedication(newData.getMedication());
		    		ptr.getDate().setSymptoms(newData.getSymptoms());
		    		return;
		    	}
		    	ptr=ptr.getNext();
		    }
		}

	// Delete a patient and clear their treatments, medications, symptoms
	 public void deletePatient(int id) {
		 if (allPatients.isEmpty()) {
		      System.out.print("the list is empty");
		      return ;
	}
		 
		 
		 else if(allPatients.getHead().getDate().getPatient_ID()==id) {
			 patients p = allPatients.getHead().getDate();
		        p.getTretment().clear();
		        p.getMedication().clear();
		        p.getSymptoms().clear();
			 allPatients.removeFirst();
			 return;
		 }
		 else if(allPatients.getTail().getDate().getPatient_ID()==id) {
			 patients p = allPatients.getTail().getDate();
		        p.getTretment().clear();
		        p.getMedication().clear();
		        p.getSymptoms().clear();
			 allPatients.removeLast();
			 return;
		 }
		 else {
			 Node<patients> ptr = allPatients.getHead().getNext();

			    while (ptr != null) {
			        if (ptr.getDate().getPatient_ID() == id) {
			            patients p = ptr.getDate();
			            p.getTretment().clear();
			            p.getMedication().clear();
			            p.getSymptoms().clear();
			            Node<patients> prev = ptr.getPrev();
			            Node<patients> next = ptr.getNext();
			            if (prev != null) prev.setNext(next);
			            if (next != null) next.setPrev(prev);

			            allPatients.length--;
			            return;
			        }
			        ptr = ptr.getNext();
			    }
		 }
	}
	// Search for a patient by ID or name
	 public patients searchPatient(int id,String name) {
			Node<patients> ptr = allPatients.getHead();
		    while (ptr != null) {
		    	if(ptr.getDate().getPatient_ID() == id || ptr.getDate().getName().equals(name)) {
		    		return ptr.getDate(); 
		    	}
		        ptr = ptr.getNext(); 
		    }
			return null; 	
		}
	 public void displayAllPatients() {
		    Node<patients> ptr = allPatients.getHead();
		    while (ptr != null) {
		        System.out.println(ptr.getDate());
		        ptr = ptr.getNext();
		    }
		}
	// Count total patients
	 public int contParet() {
		    Node<patients> curr = allPatients.getHead();
		    int count=0;
		 while(curr !=null) {
			count++;
			curr=curr.getNext();
		 }
		return count;
	 }
	 public String getPatientTreatmentText() {
		    String text = "";
		    Node<patients> temp = allPatients.getHead();
		    while (temp != null) {
		        patients p = temp.getDate();
		        text += "Patient Name: " + p.getName() + "\n";
		        text += "Condition   : " + p.getCondition() + "\n";
		        text += "Treatments  : ";

		        Node<Treatments> tNode = p.getTretment().getHead();
		        if (tNode == null) text += "No treatments found\n";
		        else {
		            while (tNode != null) {
		                text += "- " + tNode.getDate().getType();
		                if (tNode.getNext() != null) text += ", ";
		                tNode = tNode.getNext();
		            }
		            text += "\n";
		        }

		        text += "Medications : ";
		        Node<Medications> mNode = p.getMedication().getHead();
		        if (mNode == null) text += "No medications found\n";
		        else {
		            while (mNode != null) {
		                text += "- " + mNode.getDate().getName();
		                if (mNode.getNext() != null) text += ", ";
		                mNode = mNode.getNext();
		            }
		            text += "\n";
		        }

		        text += "-------------------------------------\n";
		        temp = temp.getNext();
		    }
		    return text;
		}


	 public String getMedicationAdherenceText() {
		    String text = "";
		    Node<patients> temp = allPatients.getHead();
		    while (temp != null) {
		        patients p = temp.getDate();
		        Node<Medications> node = p.getMedication().getHead();
		        if (node == null) {
		            text += p.getName() + "\t(No Medications)\n";
		        } else {
		            while (node != null) {
		                Medications m = node.getDate();
		                String lastRefill = lastRefillDate(p.getPatient_ID(), p);
		                text += p.getName() + "\t" + m.getName() + "\t" + m.getFrequency() + "\t" + lastRefill + "\n";
		                node = node.getNext();
		            }
		        }
		        temp = temp.getNext();
		    }
		    return text;
		}

	 private String lastRefillDate(int patientID,patients p) {
		    String lastDate = "N/A";
		    
			Node<Treatments> t =p.getTretment().getHead() ;
		    while (t != null) {
		        Treatments tr = t.getDate();
		        if (tr.getPatient_ID() == patientID) {
		            lastDate = tr.getEnd_Date(); 
		        }
		        t = t.getNext();
		    }
		    return lastDate;
		}


	 public patients nextpatients() {
		Node<patients> curr =allPatients.getHead();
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
	 public patients previouspatients() {
			Node<patients> curr =allPatients.getTail();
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
	 
	 public patients showPatients(int index) {
		 Node<patients> curr = allPatients.getHead();
		    int i = 0;
		    while (curr != null && i < index) {
		        curr = curr.getNext();
		        i++;
		    }
		    if (curr != null)
				return curr.getDate();
			else
				return null;
		 
	 }
	 public int getIndex(patients p) {
		    Node<patients> ptr = allPatients.getHead();
		    int index = 0;
		    while (ptr != null) {
		        if (ptr.getDate() == p) {
		            return index;
		        }
		        ptr = ptr.getNext();
		        index++;
		    }
		    return -1; 
		} 
}
//KeySystem class: link treatments, medications, and symptoms to patients
class KeySystem {
	
	private DoublyLinkList<patients> patients=new DoublyLinkList<patients>();
	private DoublyLinkList<Treatments> treatments=new DoublyLinkList<Treatments>();
	private DoublyLinkList<Symptom> symptom=new DoublyLinkList<Symptom>();
	private DoublyLinkList<Medications> medications;
	
	// Match treatments with each patient by comparing patient ID 
	// ميثود بربط المرضى مع العلاج عن طريق انه نبحث عن رقم المريض في كلاس العلاجات و نضيف العلاج ل كلاس المريض
	public void patientswhithtreatments(DoublyLinkList<patients> patients,DoublyLinkList<Treatments> treatments) {
	    Node<patients> curr=patients.getHead();
	    while(curr !=null) {
	    	patients p=curr.getDate();
	    	p.getTretment().clear();
	    	Node<Treatments> ptr = treatments.getHead();
	    	while(ptr !=null) {
	    		Treatments t=ptr.getDate();
	    		if(t.getPatient_ID()==p.getPatient_ID()) {
	    			 Treatments newT = new Treatments(t.getTreatment_ID(), t.getPatient_ID(), t.getType(), t.getStart_Date(), t.getEnd_Date());
	    			p.getTretment().addLast(newT);
	    		}
		    	ptr=ptr.getNext();

	    	}
	    	curr=curr.getNext();
	    }
		
	}
	// Link medications to the correct patient based on patient ID
	public void patientswhithMedications(DoublyLinkList<patients> patients,DoublyLinkList<Medications> medications) {
	    Node<patients> curr=patients.getHead();
	    
	    while(curr !=null) {
	    	patients p=curr.getDate();
	    	p.getMedication().clear();
		    Node<Medications>ptr=medications.getHead();

	    	while(ptr !=null) {
	    		Medications m=ptr.getDate();
	    		if(m.getPatient_ID()==p.getPatient_ID()) {
	    			p.getMedication().addLast(m);
	    		}
		    	ptr=ptr.getNext();
	    	}
	    	curr=curr.getNext();
	    }
		
	}
	 public void patientswhithSymptoms(DoublyLinkList<patients> patients, DoublyLinkList<Symptom> symptoms) {
	        Node<patients> curr = patients.getHead();
	        while (curr != null) {
	            patients p = curr.getDate();
	            p.getSymptoms().clear();
	            Node<Symptom> ptr = symptoms.getHead();
	            while (ptr != null) {
	                Symptom s = ptr.getDate();
	                p.getSymptoms().addLast(new Symptom(s.getSymptom_Description(), s.getDate_Recorded()));
	                ptr = ptr.getNext();
	            }
	            curr = curr.getNext();
	        }
	    }
}
