public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	 
        StringBuilder result = new StringBuilder();
		
        int character;
		
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		
        while ((character = reader.read()) != -1)  {
		
            result.append((char) character);
			
        
		}
        return result.toString(UTF_8);
		

	}


}