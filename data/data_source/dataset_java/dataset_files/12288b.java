public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    Set < Integer > values = Collections.newSetFromMap(new ConcurrentHashMap < Integer , Boolean > ());
		
    int i = 0;
		
    while (i < A.length)  {
		
      if (values.add (A[i])) X --;
			
      if (X == 0) return i;
			
      i++;
			
    
		}
    return -1;
		

	}


}