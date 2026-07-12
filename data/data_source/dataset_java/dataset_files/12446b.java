public class GPTCloneBench  {

 public void run()  {
	
    int value;
		    try  {
		
        value = pro.waitFor();
			
        if (outStream != null)
            outStream.close();
			
    
		} catch (InterruptedException | IOException e)  {
		
        System.out.println("Error Occur: " + e.getMessage());
			
        return;
			
    
		}
    outStream = null;
		
    System.out.println("Command exit with return value " + value);
		

	}


}