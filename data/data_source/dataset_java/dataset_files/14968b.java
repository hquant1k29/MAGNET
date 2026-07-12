public class GPTCloneBench  {

public static void main (String[] args) throws Exception  {
	
    NexmoClient client = new NexmoClient(new TokenAuthMethod(API_KEY, API_SECRET));
		
    SmsSubmissionResult[] responses = client.getSmsClient().submitMessage(new TextMessage(FROM_NUMBER, TO_NUMBER, "Hello from Nexmo!"));
		
    Arrays.asList(responses).forEach(response -> System.out.println(response));
		

	}


}