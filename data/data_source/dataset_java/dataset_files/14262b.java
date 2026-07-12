public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    String newLine = System.getProperty("line.separator");
		
    StringBuilder sb = new StringBuilder();
		
    String line;
		    try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream)))  {
		
        while ((line = reader.readLine()) != null)  {
			
            sb.append(line);
				
            sb.append(newLine);
				
        
			}
    
		}
    return sb.toString();
		

	}


}