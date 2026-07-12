public class GPTCloneBench  {

public boolean handleMessage(SOAPMessageContext context)  {
	
    SOAPMessage msg = context.getMessage();
		
    try (FileOutputStream fos = new FileOutputStream("msg.soap"))  {
		
        msg.writeTo(fos);
			
    
		} catch(Exception ex)  {
		
        Logger.getLogger(LogMessageHandler.class.getName()).log(Level.SEVERE, null, ex);
			
    
		}
    return true;
		

	}


}