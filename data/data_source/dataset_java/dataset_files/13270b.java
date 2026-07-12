public class GPTCloneBench  {

public String inputStreamToString (InputStream is) throws IOException  {
	
    byte[] bytes = new byte[1000];
		    StringBuilder x = new StringBuilder();
		    int numRead;
		
    while ((numRead = is.read(bytes)) >= 0)  {
		
        x.append(new String(bytes, 0, numRead));
			
    
		}
    return x.toString();
		

	}


}