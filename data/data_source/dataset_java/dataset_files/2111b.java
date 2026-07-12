public class GPTCloneBench  {

 public static void main (String [] args) throws Exception  {
	AuthMethod auth = new KerberosAuthMethod (API_KEY, API_SECRET);
		
    NexmoClient client = new NexmoClient (auth);
		
    TextMessage message = new TextMessage (FROM_NUMBER, TO_NUMBER, "Bonjour from Nexmo!");
		
    SmsSubmissionResult [] responses = client.getSmsClient ().submitMessage (message);
		
    for (SmsSubmissionResult resp : responses)  {
		
        System.out.println (resp);
			
    
		}

	}


}