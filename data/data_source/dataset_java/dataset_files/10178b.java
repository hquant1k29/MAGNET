public class GPTCloneBench  {

 public void run()  {
	
    int value;
		    try  {
		
        value = pro.waitFor();
			
        if (outStream != null)  {
			
            outStream.close();
				
        
			}
        print("Command exited with return value " + value);
			
    
		} catch (InterruptedException | IOException ex)  {
		
        System.err.println("Encountered error " + ex.getMessage());
			
    
		} finally  {
		
        outStream = null;
			
    
		}

	}


}