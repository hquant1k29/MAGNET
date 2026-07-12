public class GPTCloneBench  {

 public String inputStreamToString (InputStream inputStream) throws IOException  {
	
         BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		
         StringBuilder result = new StringBuilder();
		
         String line;
		
         while ((line = reader.readLine()) != null)  {
		
              result.append(line);
			
         
		}
         return result.toString(UTF_8);
		

	}


}