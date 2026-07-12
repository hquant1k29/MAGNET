public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        InputStreamReader input = new InputStreamReader(inputStream);
		
        StringBuilder result = new StringBuilder();
		
        int character;
		
        while ((character = input.read()) != -1)  {
		
            result.append((char)character);
			
        
		}
        return result.toString();
		

	}


}