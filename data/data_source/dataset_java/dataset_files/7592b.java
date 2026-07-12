public class GPTCloneBench  {

 	public boolean equals(Object object)  {
	 
 		if (this == object)  {
		 
 			return true;
			 
 		
		} 
 		if (object == null || getClass() != object.getClass())  {
		 
 			return false;
			 
 		
		} 
 		CircularList<?> that = (CircularList<?>) object;
		 
 		Element<?> first0 = first;
		 
 		Element<?> first1 = that.first;
		 
 		Element<?> current0 = first0;
		 
 		Element<?> current1 = first1;
		 
 		while (true)  {
		 
 			if (equalSequence(current0, current0, current1, current1))  {
			 
 				return true;
				 
 			
			} 
 			current1 = current1.next;
			 
 			if (current1 == first1)  {
			 
 				return false;
				 
 			
			} 
 			current0 = current0.next;
			 
 			if (current0 == first0)  {
			 
 				return false;
				 
 			
			} 
 		
		} 

	}


}