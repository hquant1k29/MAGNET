public class GPTCloneBench  {

  public boolean handleMessage (SOAPMessageContext context)  {
		try  {
		
        msg.writeTo(new FileWriter("Log.txt"));
			 
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}

	}


}