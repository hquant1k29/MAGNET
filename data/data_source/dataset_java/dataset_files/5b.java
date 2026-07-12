public class GPTCloneBench  {

public boolean handleMessage(SOAPMessageContext context)  {
	
    SOAPMessage msg = context.getMessage();
		
    try  {
		
        msg.writeTo(System.out);
			
    
		} catch (Exception ex)  {
		
        Logger.getLogger(LogMessageHandler.class.getName())
            .log(Level.WARNING, ex.getMessage());
			
    
		}
    return true;
		

	}


}