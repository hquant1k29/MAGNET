public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    String currentLine;
		
    String lineSeperator = System.getProperty("line.separator");
		
    StringBuilder stringBuilder = new StringBuilder();
		    try (BufferedReader reader = new BufferedReader (new InputStreamReader (inputStream)))  {
		
        while ((currentLine = reader.readLine()) != null)  {
			
            stringBuilder.append(currentLine);
				
            stringBuilder.append(lineSeperator);
				
        
			}
    
		}    return stringBuilder.toString();
		

	}


}