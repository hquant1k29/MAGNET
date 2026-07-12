public class GPTCloneBench  {

 public void run() {
	
    int retValue;
		
    try {
		
        retValue = pro.waitFor();
			
        System.err.println("Command exit with return value " + retValue);
			
        if(outStream != null) {
			
            outStream.close();
				
        
			}
    
		}catch (InterruptedException | IOException e) {
		
        e.printStackTrace();
			
    
		}finally {
		
        outStream = null;
			
    
		}

	} 


}