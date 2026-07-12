public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    try  {
		
        File json = new File ("test.json");
			
        Tweet [] tweets = new ObjectMapper().readValue (json, Tweet [].class);
			
        List<Tweet> tweetList = Arrays.asList(tweets);
			
        for(Tweet tweet: tweetList)
            System.out.println (tweet);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}