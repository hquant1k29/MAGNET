public class GPTCloneBench  {

public String inputStreamToString (InputStream inputStream) throws IOException  {
	
    BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));
		
    StringBuilder sb = new StringBuilder();
		
    String str;
		
    while( (str = br.readLine()) != null ) {
		
        sb.append(str).append("\n");
			
    
		}    
    return sb.toString();
		

	}


}