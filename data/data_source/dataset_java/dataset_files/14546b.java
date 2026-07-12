public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    StringBuilder resultingString = new StringBuilder();
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
		
    
    String currentLine;
		
    while((currentLine = reader.readLine()) != null)  {
		
        resultingString.append(currentLine);
			
        resultingString.append(System.getProperty("line.separator"));
			
    
		}
    return resultingString.toString();
		

	}


}