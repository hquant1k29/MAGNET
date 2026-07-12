public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
        int character;
		
        ByteArrayOutputStream result = new ByteArrayOutputStream ();
		
        while ((character = inputStream.read()) != -1)  {
		
             result.write(character);
			
        
		}
        return result.toString(UTF_8);
		

	}


}