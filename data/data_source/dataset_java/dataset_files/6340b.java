public class GPTCloneBench  {

 public boolean handleMessage (SOAPMessageContext context)  {
		try  {
		
        DataOutputStream dos = new DataOutputStream(new FileOutputStream("Log.txt"));
			
        msg.writeTo (dos);
			
        dos.close();
			 
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}

	}


}