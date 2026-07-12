public class GPTCloneBench  {

 public void run()  {
	
    int retVal = 0;
		
    try  {
		
        retVal = pro.waitFor();
			
        if (outStream != null)
            outStream.close();
			
    
		} catch (InterruptedException | IOException e)  {
		
        System.err.println("Encountered error while running the command: " + e.getMessage());
			
    
		}
    outStream = null;
		
    System.out.println("Command exit with return value " + retVal);
		

	}


}