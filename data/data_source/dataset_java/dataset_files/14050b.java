public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    AuthMethod authM = new TokenAuthMethod("API_KEY", "API_SECRET");
		
    NexmoClient nClient = new NexmoClient(authM);
		
    TextMessage textMsg = new TextMessage("FROM_NUMBER", "TO_NUMBER", "Hello, Nexmo sends greetings!");
		
    Stream.of(nClient.getSmsClient().submitMessage(textMsg)).forEach(System.out::println);
		

	}


}