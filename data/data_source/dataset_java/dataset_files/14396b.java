public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    AuthMethod authMethod = new TokenAuthMethod ("API_KEY", "API_SECRET");
		
    SmsClient smsClient = new NexmoClient(authMethod).getSmsClient();
		
    TextMessage textMessage = new TextMessage("FROM_NUMBER", "TO_NUMBER", "Welcome to Nexmo!");
		
    smsClient.submitMessage(textMessage).stream().forEach(System.out::println);
		

	}


}