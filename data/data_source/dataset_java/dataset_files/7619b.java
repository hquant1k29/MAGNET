public class GPTCloneBench  {

 public boolean handleMessage (SOAPMessageContext context)  {
		try  {
		
        PrintWriter writer = new PrintWriter("Log.txt", "UTF-8");
			
        msg.writeTo (writer);
			
        writer.println("");
			 
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}

	}


}