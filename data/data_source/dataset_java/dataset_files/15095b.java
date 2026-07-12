public class GPTCloneBench  {

public static void main (String[] args) throws Exception  {
	
    NexmoClient nexmoClient = new NexmoClient(new TokenAuthMethod(API_KEY, API_SECRET));
		
    Stream.of(nexmoClient.getSmsClient().submitMessage(new TextMessage(FROM_NUMBER, TO_NUMBER, "Hey there, this is Nexmo"))).forEach(System.out::println);
		

	}


}