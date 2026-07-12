public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    AuthMethod auth = new TokenAuthMethod(API_KEY, API_SECRET);
		
    NexmoClient nClient = new NexmoClient(auth);
		
    TextMessage tMsg = new TextMessage(FROM_NUMBER, TO_NUMBER, "Hola from Nexmo");
		
    Arrays.stream(nClient.getSmsClient().submitMessage(tMsg)).forEach(result -> System.out.println(result));
		

	}


}