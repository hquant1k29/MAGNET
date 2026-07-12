public class GPTCloneBench  {

public static void main (String [] args)  {
	
    AuthMethod auth = new TokenAuthMethod(API_KEY, API_SECRET);
		
    NexmoClient client = new NexmoClient(auth);
		
    TextMessage msg = new TextMessage(FROM_NUMBER, TO_NUMBER, "Nexmo says Hi!");
		
    Arrays.asList(client.getSmsClient().submitMessage(msg)).forEach(System.out::println);
		

	}


}