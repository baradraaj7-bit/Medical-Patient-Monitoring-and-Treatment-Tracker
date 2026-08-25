package application;

import java.io.File;
import java.util.Scanner;

public class conditionsList {
	
    DoublyLinkList<conditions> allConditions=new DoublyLinkList<>();
    ParentList p=new ParentList();
    
    public void readCondition() {
        try {
            File f1 = new File("conditions.txt");
            Scanner inp = new Scanner(f1);

            while (inp.hasNextLine()) { 
                String line = inp.nextLine();
                if (line.trim().isEmpty())
            		continue;
                int first=line.indexOf('|');
                int sacnd =line.indexOf('|',first+1);
                String name=line.substring(0,first).trim();
                String tretment=line.substring(first+1, sacnd).trim();
                DoublyLinkList<Treatments> treatmentsList = readTreatments(tretment);      
                String medication=line.substring(sacnd+1).trim();
                DoublyLinkList<Medications> medicationsList =readMedications(medication);
                
                conditions c1=new conditions(name,treatmentsList ,medicationsList);
                allConditions.addLast(c1);

            }

            inp.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public DoublyLinkList<Treatments> readTreatments(String text) {
        DoublyLinkList<Treatments> list = new DoublyLinkList<>();
        String word = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == ',') {
                if (!word.trim().isEmpty()) {
                    Treatments t = new Treatments(word.trim());
                    list.addLast(t);
                }
                word = ""; 
            } else {
                word = word + ch;
            }
        }

        if (!word.trim().isEmpty()) {
            Treatments t = new Treatments(word.trim());
            list.addLast(t);
        }

        return list;
    }
 // Read all conditions from the file
    public DoublyLinkList<Medications> readMedications(String text) {
        DoublyLinkList<Medications> list = new DoublyLinkList<>();
        String word = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == ',') {
                if (!word.trim().isEmpty()) {
                    Medications m = new Medications(word.trim());
                    list.addLast(m);
                }
                word = "";
            } else {
                word = word + ch;
            }
        }

        if (!word.trim().isEmpty()) {
            Medications m = new Medications(word.trim());
            list.addLast(m);
        }

        return list;
    }
 // Add new condition at given index
    public void addCondition(conditions c,int index) {
		Node<conditions>newNode=new Node<>(c);
		 if (allConditions.isEmpty()) {
			 allConditions.setHead(newNode);
			 allConditions.setTail(newNode);
		    }
		 else if(index==0) {
			newNode.setNext(allConditions.getHead());
			allConditions.getHead().setPrev(newNode);
			allConditions.setHead(newNode);
		}
		else if(index==allConditions.length-1) {
			newNode.setPrev(allConditions.getTail());
		    allConditions.getTail().setNext(newNode);
		    allConditions.setTail(newNode);
		}
		else {
			Node<conditions>ptr=allConditions.getHead();
			for(int i=0;i<index-1;i++) {
				ptr=ptr.getNext();
			}
				newNode.setNext(ptr.getNext());
				 newNode.setPrev(ptr);
			        ptr.getNext().setPrev(newNode);
			        ptr.setNext(newNode);		
		}
		 allConditions.length++;
	}
 // Update existing condition data
    public void updateCondition(String ConditionName,conditions newData) {
		Node<conditions> ptr = allConditions.getHead();
	    while (ptr != null) {
	    	if(ptr.getDate().getConditionName().equals(ConditionName)) {
	    		ptr.getDate().setConditionName(newData.getConditionName());
	    		ptr.getDate().setMedication(newData.getMedication());
	    		ptr.getDate().setTretment(newData.getTretment());
	    		return;
	    	}
	    	ptr=ptr.getNext();
	    }
	}
 // Delete condition by name
  	public void deleteCondition(String ConditionName) {
  		 if (allConditions.isEmpty()) {
  		      System.out.print("the list is empty");
  		      return ;
  	}
  		 
  		 
  		 else if(allConditions.getHead().getDate().getConditionName().equals(ConditionName)) {
  			   conditions c = allConditions.getHead().getDate();
  		        c.getTretment().clear();
  		        c.getMedication().clear();
  		        allConditions.removeFirst();
  			 return;
  		 }
  		 else if(allConditions.getTail().getDate().getConditionName().equals(ConditionName)) {
  			   conditions c = allConditions.getHead().getDate();
  		        c.getTretment().clear();
  		        c.getMedication().clear();
  		        allConditions.removeLast();
  			 return;
  		 }
  		 else {
  			 Node<conditions> ptr =allConditions.getHead().getNext();

  			    while (ptr != null) {
  			        if (ptr.getDate().getConditionName().equals(ConditionName)) {
  			        	conditions c = ptr.getDate();
  			            c.getTretment().clear();
  			            c.getMedication().clear();
  			            Node<conditions> prev = ptr.getPrev();
  			            Node<conditions> next = ptr.getNext();
  			            if (prev != null) prev.setNext(next);
  			            if (next != null) next.setPrev(prev);

  			            allConditions.length--;
  			            return;
  			        }
  			        ptr = ptr.getNext();
  			    }
  		 }
  	}
  //بعرض كل االعلاجات و الادوية حسب اسم الحالة لي بدي ياها
  	public void viewPatientsWithCondition(String conditionName,DoublyLinkList<patients> allPatients) {
  	    Node<patients> ptr = allPatients.getHead();
  	    while (ptr != null) {
  	        patients p = ptr.getDate();
  	        if (p.getCondition().equals(conditionName)) {
  	            System.out.println(p);
  	        }
  	        ptr = ptr.getNext();
  	    }
  	}
  	public int countPatientsByCondition(String conditionName,DoublyLinkList<patients> allPatients) {
  	    if (p.allPatients.isEmpty())
  	    	return 0;

  	    Node<patients> ptr = allPatients.getHead();
  	    int count = 0;

  	    while (ptr != null) {
  	        patients p = ptr.getDate();
  	        if (p.getCondition().equalsIgnoreCase(conditionName)) {
  	            count++;
  	        }
  	        ptr = ptr.getNext();
  	    }

  	    return count;
  	}

  	public void ascendingOrderByCondition() {
  	    if (allConditions.isEmpty() || allConditions.getHead().getNext() == null)
  	        return;

  	    Node<conditions> curr = allConditions.getHead();

  	    while (curr != null) {
  	        Node<conditions> ptr = allConditions.getHead();

  	        while (ptr.getNext() != null) {
  	            String name1 = ptr.getDate().getConditionName();
  	            String name2 = ptr.getNext().getDate().getConditionName();

  	            if (name1.compareToIgnoreCase(name2) > 0) {
  	                // تبادل العناصر
  	                conditions temp = ptr.getDate();
  	                ptr.setDate(ptr.getNext().getDate());
  	                ptr.getNext().setDate(temp);
  	            }

  	            ptr = ptr.getNext(); 
  	        }

  	        curr = curr.getNext(); 
  	    }
  	}

  	public conditions nextconditions() {
  	  Node<conditions> curr =allConditions.getHead();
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
	 public conditions previousconditions() { 
		  Node<conditions> curr =allConditions.getTail();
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
	 public String getConditionSummaryText(DoublyLinkList<patients> allPatients) {
		    if (allPatients.isEmpty())
		    	return "No conditions found.";

		    String text = "";
		    text += "Condition\tPatients\tTreatments\tMedications\n";
		    text += "--------------------------------------------------------------\n";

		    DoublyLinkList<String> processedConditions = new DoublyLinkList<>();

		    Node<patients> curr = allPatients.getHead();
		    while (curr != null) {
		        String condName = curr.getDate().getCondition();

		        // تخطي إذا تمت معالجة هذه الحالة مسبقًا
		        boolean alreadyProcessed = false;
		        Node<String> check = processedConditions.getHead();
		        while (check != null) {
		            if (check.getDate().equalsIgnoreCase(condName)) {
		                alreadyProcessed = true;
		                break;
		            }
		            check = check.getNext();
		        }
		        if (alreadyProcessed) {
		            curr = curr.getNext();
		            continue;
		        }

		        // عدّ المرضى لهذه الحالة
		        int countPatients = 0;
		        Node<patients> temp = allPatients.getHead();
		        while (temp != null) {
		            if (temp.getDate().getCondition().equalsIgnoreCase(condName)) {
		                countPatients++;
		            }
		            temp = temp.getNext();
		        }

		        // تجميع العلاجات
		        String treatmentsList = "";
		        temp = allPatients.getHead();
		        while (temp != null) {
		            if (temp.getDate().getCondition().equalsIgnoreCase(condName)) {
		                Node<Treatments> tNode = temp.getDate().getTretment().getHead();
		                while (tNode != null) {
		                    if (!treatmentsList.isEmpty()) treatmentsList += ", ";
		                    treatmentsList += tNode.getDate().getType();
		                    tNode = tNode.getNext();
		                }
		            }
		            temp = temp.getNext();
		        }

		        // تجميع الأدوية
		        String medicationsList = "";
		        temp = allPatients.getHead();
		        while (temp != null) {
		            if (temp.getDate().getCondition().equalsIgnoreCase(condName)) {
		                Node<Medications> mNode = temp.getDate().getMedication().getHead();
		                while (mNode != null) {
		                    if (!medicationsList.isEmpty()) medicationsList += ", ";
		                    medicationsList += mNode.getDate().getName();
		                    mNode = mNode.getNext();
		                }
		            }
		            temp = temp.getNext();
		        }

		        text += condName + "\t" + countPatients + "\t\t" + treatmentsList + "\t" + medicationsList + "\n";

		        processedConditions.addLast(condName);

		        curr = curr.getNext();
		    }

		    return text;
		}


}
