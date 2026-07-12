public class GPTCloneBench  {

private static String merge (String...strings)  {
	
    StringBuilder sb = new StringBuilder ();
		
    int step;
		
    boolean polished;
		
    step = 0;
		
    polished = true;
		
    while (polished)  {
		
        polished = false;
			
        for (String s : strings)  {
			
            if (step < s.length ())  {
				
                sb.append (s.charAt (step));
					
                polished = true;
					
            
				}
        
			}
        step ++;
			
    
		}
    return sb.toString ();
		

	}


}