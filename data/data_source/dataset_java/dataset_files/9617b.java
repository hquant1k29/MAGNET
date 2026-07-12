public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    Set < Integer > values = new HashSet < Integer > ();
		
    int res = -1;
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (values.add (A [i]) && X == 0) 
            res = i;
			
        else 
            X--;
			
    
		}
    return res;
		

	}


}