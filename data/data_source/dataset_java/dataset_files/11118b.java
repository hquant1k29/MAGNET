public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        Reader reader = new InputStreamReader(inputStream);
		 
        StringBuilder result = new StringBuilder();
		
        int character;
		
        while ((character = reader.read()) != -1)  {
		
            result.append((char) character);
			
        
		}
        return result.toString(UTF_8);
		

	}


}