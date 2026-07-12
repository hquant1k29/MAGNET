public class GPTCloneBench  {

 	public boolean equals(Object object)  {
	 
 		if (this == object)  {
		 
 			return true;
			 
 		
		} 
 
 		if (object == null)  {
		 
 			return false;
			 
 		
		} 
 
 		if (!(object instanceof CircularList<?>))  {
		 
 			return false;
			 
 		
		} 
 
 		CircularList<?> that = (CircularList<?>) object;
		 
 
 		Element<?> current0 = first;
		 
 		Element<?> current1 = that.first;
		 
 
 		while (true)  {
		 
 			if (equalSequence(current0, current0, current1, current1))  {
			 
 				return true;
				 
 			
			} 
 
 			if (current1.next == first && current0.next == first)  {
			 
 				return false;
				 
 			
			} 
 
 			current0 = current0.next;
			 
 			current1 = current1.next;
			 
 		
		} 

	}


}