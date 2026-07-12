public class GPTCloneBench  {

 public boolean handleMessage (SOAPMessageContext context)  {
		try  {
		
        OutputStreamWriter writer = new OutputStreamWriter(System.out);
			
        msg.writeTo (writer);
			
        writer.flush();
			
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}

	}


}