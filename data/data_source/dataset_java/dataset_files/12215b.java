public class GPTCloneBench  {

public void run()  {
	
    try  {
		
        int retValue = pro.waitFor();
			
        System.out.println("Command exit with return value " + retValue);
			
        outStream.close();
			
        outStream = null;
			
    
		} catch (InterruptedException | IOException e)  {
		
        Logger logger = Logger.getLogger(getClass().getName());
			
        logger.log(Level.SEVERE, e.getMessage(), e);
			
    
		}

	}


}