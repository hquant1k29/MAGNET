public class GPTCloneBench  {

public boolean handleMessage(SOAPMessageContext context)  {
	
    SOAPMessage msg = context.getMessage();
		
    try  {
		
        System.out.println(msg.toString());
			
    
		} catch(Exception ex)  {
		
        Logger.getLogger(LogMessageHandler.class.getName()).severe(ex.toString());
			
    
		}
    return true;
		

	}


}