public class GPTCloneBench  {

 public void run()  {
	
    int retVal = 0;
		
    try  {
		
        retVal = pro.waitFor();
			
        if (outStream != null)  {
			
            outStream.close();
				
        
			}
        System.out.println("Command exited with return value " + retVal);
			
    
		} catch (InterruptedException | IOException e)  {
		
        System.err.println("Encountered error while running the command: " + e.getMessage());
			
    
		}
    outStream = null;
		

	}


}