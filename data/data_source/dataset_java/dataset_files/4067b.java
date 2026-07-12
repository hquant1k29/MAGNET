public class GPTCloneBench  {

 
public static int TestTryFinallyBlock ()  {
	
    int i = 10;
		
    try  {
		
        return i;
			
    
		} finally  {
		
        i = 40;
			
        System.out.println ("local: " + i);
			
    
		}

	}


}