public class GPTCloneBench  {

 
public static int TestTryFinallyBlock ()  {
	
    int i;
		
    try  {
		
        i = 10;
			
        return i;
			
    
		} finally  {
		
        i = 40;
			
        System.out.println ("local: "+i);
			
    
		}

	}


}