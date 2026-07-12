public class GPTCloneBench  {

 
public static int TestTryFinallyBlock ()  {
	
    int i = 0;
		
    try  {
		
        i = 10;
			
    
		} finally  {
		
        System.out.println ("local: " + i);
			
        i = 40;
			
        return i;
			
    
		}

	}


}