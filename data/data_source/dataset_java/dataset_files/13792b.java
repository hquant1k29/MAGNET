public class GPTCloneBench  {

public static void main (String [] args) throws Exception  {
	
    ObjectMapper mapper = new ObjectMapper ();
		
    File json = new File ("test.json");
		
    try  {
		
        Tweet [] tweets = mapper.readValue (json, Tweet [].class);
			
        PrintStream printStream = System.out;
			
        Arrays.stream(tweets).forEach(printStream::println);
			
    
		} catch (IOException ex)  {
		
        ex.printStackTrace ();
			
    
		}

	}


}