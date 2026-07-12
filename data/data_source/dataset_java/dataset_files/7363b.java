public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    StringBuilder resultString = new StringBuilder();
		
    BufferReader reader = new BufferReader(new InputStreamReader(inputStream));
		
    boolean startString = false;
		    String line;
		
    while ((line = reader.readLine()) != null)  {
		
        if (startString)  {
			
            resultString.append(System.getProperty("line.separator"));
				
        
			}        resultString.append(line);
			
        startString = true;
			
    
		}    return resultString.toString();
		

	}


}