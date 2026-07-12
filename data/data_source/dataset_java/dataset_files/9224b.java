public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    ObjectMapper mapper = new ObjectMapper ();
		
    try  {
		
        File json = new File ("test.json");
			
        Tweet [] tweets = mapper.readValue (json, Tweet [].class);
			
        for(Tweet tweet: tweets)
            System.out.println (tweet);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}