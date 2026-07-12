public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    AuthMethod authMethod = new TokenAuthMethod(API_KEY, API_SECRET);
		
    NexmoClient client = new NexmoClient(authMethod);
		
    TextMessage textMessage = new TextMessage(FROM_NUMBER, TO_NUMBER, "Hello There!");
		
    for(SmsSubmissionResult response : client.getSmsClient().submitMessage(textMessage))  {
		
        System.out.println(response);
			
    
		}

	}


}