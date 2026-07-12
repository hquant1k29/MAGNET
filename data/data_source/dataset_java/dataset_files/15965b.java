public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        int character;
		
        String result = "";
		
        while ((character = inputStream.read()) != -1)  {
		
             result += (char) character;
			
        
		}
        return result;
		

	}


}