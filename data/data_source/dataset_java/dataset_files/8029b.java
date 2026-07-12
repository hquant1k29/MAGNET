public class GPTCloneBench  {

 
public static int TestTryFinallyBlock ()  {
	
    int i = 0;
		
    try  {
		
        i = 10;
			
        System.out.println ("local: " + i);
			
    
		}
    finally  {
		
        i = 40;
			
        return i;
			
    
		}

	}


}