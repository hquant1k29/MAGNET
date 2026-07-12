public class GPTCloneBench  {

    
 public static int solution (int X, int [] A)  {
	
    Set < Integer > values = new ConcurrentSkipListSet < Integer > ();
		
    int i = 0;
		
    int length = A.length;
		
    while (length-- > 0)  {
		
        if (values.add(A[i])) X --;
			
        if(X == 0) return i;
			
        i++;
			
    
		}
    return -1;
		

	}


}