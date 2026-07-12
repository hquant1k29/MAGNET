public class GPTCloneBench  {

 
public static int TestTryFinallyBlock ()  {
	
    int i = 0;
		
    try  {
		
        System.out.println ("local: " + i);
			
        i = 10;
			
        return i;
			
    
		}
    finally  {
		
        i = 40;
			
    
		}

	}


}