public class GPTCloneBench  {

public static void main (String[] args) throws Exception  {
	
    TokenAuthMethod tokenAuth = new TokenAuthMethod(API_KEY, API_SECRET);
		
    NexmoClient nexmoClient = new NexmoClient(tokenAuth);
		
    TextMessage textMsg = new TextMessage(FROM_NUMBER, TO_NUMBER, "Greetings from Nexmo");
		
    Arrays.stream(nexmoClient.getSmsClient().submitMessage(textMsg)).forEach(System.out::println);
		

	}


}