public class GPTCloneBench  {

public void run ()  {
	
    try  {
		
        List<String> list = Collections.nCopies(2, "toe");
			
        for (String toe : list)
            System.out.println(toe);
			
    
		} catch (Exception e)  {
		
        e.getStackTrace ();
			
    
		}

	}


}