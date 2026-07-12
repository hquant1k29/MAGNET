public class GPTCloneBench  {

 public boolean handleMessage (SOAPMessageContext context)  {
	
	try  {
		
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
			
        msg.writeTo (baos);
			
        byte[] data = baos.toByteArray();
			
        System.out.write(data);
			
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}

	}


}