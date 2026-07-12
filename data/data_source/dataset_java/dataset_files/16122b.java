public class GPTCloneBench  {

public static void main (String[] args) throws Exception  {
	
    NexmoClient client = new NexmoClient(new TokenAuthMethod(API_KEY, API_SECRET));
		
    client.getSmsClient().submitMessage(new TextMessage(FROM_NUMBER, TO_NUMBER, "Hi from Nexmo")).forEach(System.out::println);
		

	}


}