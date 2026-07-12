public class GPTCloneBench  {

public boolean handleMessage (SOAPMessageContext context1, SOAPMessageContext context2)  {
	
    SOAPMessage msg1 = context1.getMessage ();
		
    SOAPMessage msg2 = context2.getMessage ();
		
    try  {
		
        msg1.writeTo (System.out);
			
        msg2.writeTo (System.out);
			
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}
    return true;
		

	}


}