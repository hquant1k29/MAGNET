public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int index = -1;
		
    Stack < Integer > values = new Stack < Integer > ();
		
    for (int i = 0;
		
    i < A.length;
		 i++)  {
		
        if (!values.contains (A[i]))  {
			
            values.add (A[i]);
				
            X --;
				
            if (X == 0) index = Math.max(index, i);
				
        
			}
    
		}
    return index;
		

	}


}