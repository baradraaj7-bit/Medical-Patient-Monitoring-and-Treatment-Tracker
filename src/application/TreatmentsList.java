package application;

import java.io.File;
import java.util.Scanner;

public class TreatmentsList {
	
	 DoublyLinkList<Treatments> treatments = new DoublyLinkList<>();
      //// It can read from file, add, update, delete, sort, and navigate treatments
	 public void readTreatments(){
	        try {
	            File f1 = new File("treatments.txt");
	            Scanner inp = new Scanner(f1);

	            while (inp.hasNextLine()) {
	                String line = inp.nextLine();
	                int first=line.indexOf(',');
	                int second=line.indexOf(',',first+1);
	                int third=line.indexOf(',',second+1);
	                int fourth=line.indexOf(',',third+1);
	                 
	                String id=line.substring(0, first).trim();
	                int Patient_ID = Integer.parseInt(line.substring(first+1, second).trim());
	                String  Type= line.substring(second+1, third).trim();  
	                String Start_Date = line.substring(third + 1, fourth).trim();
	                String End_Date = line.substring(fourth + 1).trim();
	                Treatments t=new Treatments(id, Patient_ID, Type, Start_Date, End_Date);
	                treatments.addLast(t);
	                ParentList pL=new ParentList();
	                patients p =pL.showPatients(Patient_ID);
	                if(p != null) {
	                    p.getTretment().addLast(t);
	                }
	            }

	            inp.close();

	        } catch (Exception e) {
	            System.out.println(e.getMessage());
	        }
	    }
	 public void addTreatments(Treatments t,int index) {
			Node<Treatments>newNode=new Node<>(t);
			 if (treatments.isEmpty()) {
				 treatments.setHead(newNode);
				 treatments.setTail(newNode);
			    }
			 else if(index==0) {
				newNode.setNext(treatments.getHead());
				treatments.getHead().setPrev(newNode);
				treatments.setHead(newNode);
			}
			else if(index==treatments.length) {
				 newNode.setPrev(treatments.getTail());
			        treatments.getTail().setNext(newNode);
			        treatments.setTail(newNode);
			}
			else {
				Node<Treatments>ptr=treatments.getHead();
				for(int i=0;i<index-1;i++) {
					ptr=ptr.getNext();
				}
					newNode.setNext(ptr.getNext());
					 newNode.setPrev(ptr);
				        ptr.getNext().setPrev(newNode);
				        ptr.setNext(newNode);		
			}
			 treatments.length++;
		}
	 public void updateTreatments(String Treatment_ID, Treatments newData) {
			Node<Treatments> ptr =treatments.getHead();
		    while (ptr != null) {
		    	if(ptr.getDate().getTreatment_ID().equals(Treatment_ID)) {
		    		ptr.getDate().setTreatment_ID(newData.getTreatment_ID());
		    		ptr.getDate().setPatient_ID(newData.getPatient_ID());
		    		ptr.getDate().setType(newData.getType());
		    		ptr.getDate().setStart_Date(newData.getStart_Date());
		    		ptr.getDate().setEnd_Date(newData.getEnd_Date());
		    		return;
		    	}
		    	ptr=ptr.getNext();
		    }
		}
	 public void deleteTreatments(String Treatment_ID) {
		    if (treatments.isEmpty()) {
		        System.out.print("The list is empty");
		        return;
		    }

		    if (treatments.getHead().getDate().getTreatment_ID().equals(Treatment_ID)) {
		        Treatments t = treatments.getHead().getDate();
		        treatments.removeFirst();
		        return;
		    }

		    if (treatments.getTail().getDate().getTreatment_ID().equals(Treatment_ID)) {
		        Treatments t = treatments.getTail().getDate();
		        treatments.removeLast();
		        return;
		    }

		    Node<Treatments> ptr = treatments.getHead().getNext();
		    while (ptr != null) {
		        if (ptr.getDate().getTreatment_ID().equals(Treatment_ID)) {
		            Treatments t = ptr.getDate();
		            Node<Treatments> prev = ptr.getPrev();
		            Node<Treatments> next = ptr.getNext();

		            if (prev != null) prev.setNext(next);
		            if (next != null) next.setPrev(prev);

		            if (ptr == treatments.getHead()) treatments.setHead(next);
		            if (ptr == treatments.getTail()) treatments.setTail(prev);

		            treatments.length--;
		            return;
		        }
		        ptr = ptr.getNext();
		    }
		}

	

	 public void sortByName() {
		    Node<Treatments> curr = treatments.getHead();

		    while (curr != null) {
		        Node<Treatments> ptr = curr.getNext(); 
		        while (ptr != null) {
		            String type1 = curr.getDate().getType().toLowerCase();
		            String type2 = ptr.getDate().getType().toLowerCase();

		            if (type1.compareTo(type2) > 0) { 
		                Treatments temp = curr.getDate();
		                curr.setDate(ptr.getDate());
		                ptr.setDate(temp);
		            }

		            ptr = ptr.getNext();
		        }

		        curr = curr.getNext();
		    }
		}
	 public void sortByDate() {
		    Node<Treatments> curr = treatments.getHead();

		    while (curr != null) {
		        Node<Treatments> ptr = curr.getNext();

		        while (ptr != null) {

		            String year1 = curr.getDate().getStart_Date().substring(6, 10);
		            String year2 = ptr.getDate().getStart_Date().substring(6, 10);

		            String month1 = curr.getDate().getStart_Date().substring(3, 5);
		            String month2 = ptr.getDate().getStart_Date().substring(3, 5);

		            String day1 = curr.getDate().getStart_Date().substring(0, 2);
		            String day2 = ptr.getDate().getStart_Date().substring(0, 2);

		            if (year1.compareTo(year2) > 0 ||
		                (year1.equals(year2) && month1.compareTo(month2) > 0) ||
		                (year1.equals(year2) && month1.equals(month2) && day1.compareTo(day2) > 0)) {

		                Treatments temp = curr.getDate();
		                curr.setDate(ptr.getDate());
		                ptr.setDate(temp);
		            }

		            ptr = ptr.getNext();
		        }

		        curr = curr.getNext();
		    }
		}

	 public Treatments nextTreatments() {
			Node<Treatments> curr =treatments.getHead();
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
		 public Treatments previousTreatments() {
				Node<Treatments> curr =treatments.getTail();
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
		 public void reverseList(TreatmentsList list) {
			    Node<Treatments> curr = list.treatments.getHead();
			    Node<Treatments> prev = null;
			    Node<Treatments> next = null;

			    while (curr != null) {
			        next = curr.getNext();
			        curr.setNext(prev);
			        curr.setPrev(next);
			        prev = curr;
			        curr = next;
			    }

			    Node<Treatments> oldHead = list.treatments.getHead();
			    list.treatments.setHead(list.treatments.getTail());
			    list.treatments.setTail(oldHead);
			}

 }
