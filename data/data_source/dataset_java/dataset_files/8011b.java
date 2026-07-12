public class GPTCloneBench  {

 
public static int TestTryFinallyBlock ()  {
	
    int i = 0;
		
    try  {
		
        System.out.println ("local: " + i);
			
        i = 10;
			
    
		} finally  {
		
        i = 40;
			
        return i;
			
    
		}

	}


}