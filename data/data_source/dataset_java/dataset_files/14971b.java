public class GPTCloneBench  {

public String  inputStreamToString (InputStream inputStream) throws IOException  {
	
        StringBuilder result = new StringBuilder();
		
        int character;
		
        while ((character = inputStream.read()) != -1)  {
		 
            result.append((char)character);
			
        
		}
        return result.toString();
		

	}


}