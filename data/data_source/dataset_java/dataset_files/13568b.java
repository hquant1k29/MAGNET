public class GPTCloneBench  {

 public void run()  {
	    int retValue = 0;
		    try  {
		
        retValue = pro.waitFor();
			        if (outStream != null)  {
			
            outStream.close();
				
        
			}
    
		} catch (InterruptedException | IOException e)  {
		
        e.printStackTrace();
			
    
		} finally  {
		
        System.out.println("Command exit with return value " + retValue);
			
        outStream = null;
			
    
		}

	}


}