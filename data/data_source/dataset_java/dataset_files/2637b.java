public class GPTCloneBench  {

public void execute()  {
	
    try  {
		
        int processCode = pro.waitFor ();
			
        System.out.println ("The command returned value: " + processCode);
			
        outStream.close ();
			
        outStream = null;
			
    
		} catch (InterruptedException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}