public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    Set < Integer > values = new HashSet < Integer > ();
		
    int retVal = -1;
		    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (values.add (A [i])) X --;
			
        if (X == 0) retVal = i;
			
    
		}
    return retVal;
		

	}


}