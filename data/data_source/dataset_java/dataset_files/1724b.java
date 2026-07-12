public class GPTCloneBench  {

public void execute()  {
	
    try  {
		
        int retValue = pro.waitFor();
			
        System.out.println("Command exit with return value " + retValue);
			
        if (outStream != null)  {
			
            outStream.close();
				
            outStream = null;
				
        
			}
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}