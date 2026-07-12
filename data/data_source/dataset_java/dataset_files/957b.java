public class GPTCloneBench  {

private static String merge (String...strings)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int arm;
		
    boolean improved;
		
    arm = 0;
		
    improved = true;
		
    while (improved)  {
		
        improved = false;
			
        for (String s : strings)  {
			
            if (arm < s.length ())  {
				
                sb.append (s.charAt (arm));
					
                improved = true;
					
            
				}
        
			}
        arm ++;
			
    
		}
    return sb.toString ();
		

	}


}