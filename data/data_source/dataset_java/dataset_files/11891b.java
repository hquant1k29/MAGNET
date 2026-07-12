public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    StringBuilder resultString = new StringBuilder();
		
    String currentLine;
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		    while ((currentLine = reader.readLine()) != null)  {
		
        resultString.append(currentLine);
			
        resultString.append(System.getProperty("line.separator"));
			
    
		}    return resultString.toString();
		

	}


}