public class GPTCloneBench  {

 public boolean handleMessage (SOAPMessageContext context)  {
		try  {
		
        OutputStream os = new ByteArrayOutputStream();
			
        msg.writeTo(os);
			
        InputStream is = new ByteArrayInputStream(((ByteArrayOutputStream) os).toByteArray());
			
        System.out.print(is);
			 
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}

	}


}