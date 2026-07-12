public class GPTCloneBench  {

 public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		
    String line;
		
    boolean flag = false;
		
    StringBuilder sb = new StringBuilder();
		    while ((line = reader.readLine()) != null)  {
		
        sb.append(flag ? System.getProperty("line.separator") : "")
            .append(line);
			
        flag = true;
			
    
		}    return sb.toString();
		

	}


}