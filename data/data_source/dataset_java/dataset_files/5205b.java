public class GPTCloneBench  {

public static void main (String args [])  {
	
    GSMConnect gsm = new GSMConnect (comPort);
		
    if (gsm.init ())  {
		
        try  {
			
            System.out.println ("Initialization Success");
				
            gsm.connect ();
				
            gsm.checkStatus ();
				
            gsm.sendMessage ("+91XXXXXXXX", "Trial Success");
				
            gsm.hangup ();
				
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