public class GPTCloneBench  {

public static void main (String args [])  {
	
    GSMConnect gsm = new GSMConnect (comPort);
		
    if (gsm.init ())  {
		
        try  {
			
            InitResult initResult = new InitResult();
				
            initResult.printResult (gsm);
				
            ConnectMessage cMsg = new ConnectMessage();
				
            cMsg.sendMessage (gsm);
				
            HangupResult hResult = new HangupResult();
				
            hResult.printResult (gsm);
				
            gsm.closePort ();
				
            gsm.outCommand ();
				
            System.exit (1);
				
        
			} catch (Exception e)  {
			
            e.printStackTrace ();
				
        
			}
    
		} else  {
		
        System.out.println ("Can't init this card");
			
    
		}

	}


}