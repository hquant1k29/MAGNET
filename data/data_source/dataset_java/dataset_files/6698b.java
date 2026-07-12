public class GPTCloneBench  {

 public static void main (String [] args) throws Exception  {
	AuthMethod auth = AuthMethodFactory.createExternalAuthMethod(API_KEY, API_SECRET);
		
    NexmoClient client = new NexmoClient (auth);
		
    TextMessage message = new TextMessage (FROM_NUMBER, TO_NUMBER, "Howdy from Nexmo!");
		
    SmsSubmissionResult [] responses = client.getSmsClient ().submitMessage (message);
		
    for (SmsSubmissionResult response : responses)  {
		
        System.out.println ("Message sent: " + response);
			
    
		}

	}


}