public class GPTCloneBench  {

 public boolean handleMessage (SOAPMessageContext context)  {
		
try  {
		
        OutputStream outputStream = new FileOutputStream("Log.txt");
			
        msg.writeTo (outputStream);
			
        outputStream.close();
			
    
		} catch (Exception ex)  {
		
        Logger.getLogger (LogMessageHandler.class.getName ()).log (Level.SEVERE, null, ex);
			
    
		}

	}


}