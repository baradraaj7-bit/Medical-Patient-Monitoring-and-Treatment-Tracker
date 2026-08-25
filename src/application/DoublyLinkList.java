package application;
public class DoublyLinkList<T> {
	 private Node<T> head;
	 private Node<T> tail;
	 int length;
	
	 
	 public boolean isEmpty() {
			return length ==0;
		}
	 public final T getFirst() {
			if(isEmpty())
				return null;
			return head.getDate();		
		}
		public final T getLast() {
			if(isEmpty())
				return null;
			return tail.getDate();
		}
		public void addFirst(T date) {
			Node <T>newnode=new Node <T>(date);
			if(isEmpty())
			head=tail=newnode;
			
			else
			{
				newnode.setNext(head);
				head.setPrev(newnode);
				head = newnode;
			}
			length++;	
		}
		public void addLast(T date) {
			Node <T>newnode=new Node <T>(date);
			if(isEmpty())
			head=tail=newnode;
			else {
				tail.setNext(newnode);
				newnode.setPrev(tail);
				tail=newnode;
			}
			length++;			
		}
		public final void add(int index,T data) {
			Node <T>newnode=new Node<T>(data);

			if(index<0 || index>=length) {
				throw new IllegalArgumentException(" is Empty");
			}
			else if(index==0) {
				addFirst(data);
			}
			else if(index==length-1) {
				addLast(data);
			}
			else {
				Node <T>curr=head.getNext();
				for(int i=0;i<index-1;i++) {
					curr=curr.getNext();
				}
				newnode.setNext(curr.getNext());
				curr.getNext().setPrev(newnode);
				curr.setNext(newnode);
				newnode.setPrev(curr);
				length++;
			}
		}
		public final  boolean removeFirst() {
			if (isEmpty())
				return false;
			else if(length==1)
				head=tail=null;
			else {
				 Node <T>team=head;
			      head=head.getNext();
			      team.setNext(null);
			}		length--;

			return true;	}
		public final boolean removeLast() {
			if (isEmpty())
				return false;
			else if(length==1)
				head=tail=null;
			else {
				 Node <T>temp=tail;
				 tail=tail.getPrev();
				 tail.setNext(null);
				 temp.setPrev(null);
			}
			length--;
		     return true ;

		}
		public final boolean remove(int index) {
			if(index<0 || index>=length) {
				throw new IllegalArgumentException("Index out of bounds");
			}
			else if(index==0) {
				return removeFirst();
			}
			else if(index==length-1) {
				return removeLast();
			}
			else {
				Node <T> curr=head;
			    for(int i=0;i<index-1;i++) { 
				   curr= curr.getNext();
			    }
			    curr.setNext(curr.getNext().getNext());
			    curr.getNext().setPrev(curr);
	            length--;
	    		return true;

			}
		}
		public final boolean remove(T data) {
			if(data == null) {
				throw new IllegalArgumentException("data cannot be null");
			}
			else if(isEmpty()) {
				return false;
			}
			else if(data.equals(head.getDate())) {
				return removeFirst();
			}
			else if(data.equals(tail.getDate())) {
				return removeLast();
			}
			else {
				Node <T> curr=head.getNext();
				int index=1;
			     while(curr != tail) {
			    	 if(curr.getDate().equals(data)) {
			    		 return remove(index);
			    	 }
			    	 curr=curr.getNext();
			    	 index++;
			     }
			    }
			return false;
			}
		public Node<T> getHead() {
			return head;
		}
		public void setHead(Node<T> head) {
			this.head = head;
		}
		public Node<T> getTail() {
			return tail;
		}
		public void setTail(Node<T> tail) {
			this.tail = tail;
		}
		public void clear() {
		    head = null;
		    tail = null;
		    length = 0;
		}
		public boolean contains(T value) {
		    Node<T> curr = head;
		    while (curr != null) {
		        if (curr.getDate().equals(value)) {
		            return true;
		        }
		        curr = curr.getNext();
		    }
		    return false;
		}

}

 class Node<T> {
    private T data;
    private Node<T> next;
    private Node<T> prev;

    public Node(T data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }

    public T getDate() {
        return data;
    }

    public void setDate(T data) {
        this.data = data;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public Node<T> getPrev() {
        return prev;
    }

    public void setPrev(Node<T> prev) {
        this.prev = prev;
    }
}