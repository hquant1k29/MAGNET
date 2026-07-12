public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    try  {
		
        File json = new File ("test.json");
			
        Tweet [] tweets = new ObjectMapper ().readValue (json, Tweet [].class);
			
        Arrays.asList (tweets).forEach (System.out::println);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}