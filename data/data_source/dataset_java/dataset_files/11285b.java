public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    StringBuilder resultString = new StringBuilder();
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
		
    boolean flag = false;
		
    
    String currentLine;
		
    while ((currentLine = reader.readLine()) != null)  {
		
        if (flag)  {
			
            resultString.append(System.getProperty("line.separator"));
				
        
			}        resultString.append(currentLine);
			
        flag = true;
			
    
		}
    return resultString.toString();
		

	}


}