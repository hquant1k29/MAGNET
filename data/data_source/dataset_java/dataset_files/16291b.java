public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int index = -1;
		
    Map < Integer, Integer > values = new HashMap < Integer, Integer > ();
		
    for (int i = 0;
		
    i < A.length;
		 i++)  {
		
        if (!values.containsKey(A[i]))  {
			
            values.put (A[i], i);
				
            X --;
				
            if (X == 0) index = i;
				
        
			}
    
		}
    return index;
		

	}


}