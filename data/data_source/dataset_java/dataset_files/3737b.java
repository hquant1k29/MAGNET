public class GPTCloneBench  {

public void execute()  {
	
    try  {
		
        int retValue = pro.waitFor ();
			
        println ("Command exited with return value " + retValue);
			
        outStream.close ();
			
        outStream = null;
			
    
		} catch (Exception e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}