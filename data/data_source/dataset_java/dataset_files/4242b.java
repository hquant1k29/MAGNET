public class GPTCloneBench  {

public static int TestTryFinallyBlock ()  {
	
    int i = 0;
		
    try  {
		
        i = 30;
			
        return i;
			
    
		} finally  {
		
        i = 80;
			
        System.out.println ("local: " + i);
			
    
		}

	}


}