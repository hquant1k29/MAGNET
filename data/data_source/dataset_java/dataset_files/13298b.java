public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, UTF_8));
		
    String line;
		
    StringBuilder builder = new StringBuilder();
		    while((line = reader.readLine()) != null)  {
		
        if(builder.length() > 0)  {
			
            builder.append(System.getProperty("line.separator"));
				
        
			}
        builder.append(line);
			
    
		}
    return builder.toString();
		

	}


}