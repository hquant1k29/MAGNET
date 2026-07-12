public class GPTCloneBench  {

public String inputStreamToString (InputStream stream) throws IOException  {
	
    StringBuilder strBuilder = new StringBuilder();
		
    String line;
		
    try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(stream, UTF_8)))  {
		
      while ((line = bufferedReader.readLine()) != null)  {
			
        strBuilder.append(line);
				
      
			}
    
		}
    return stringBuilder.toString ();
		

	}


}