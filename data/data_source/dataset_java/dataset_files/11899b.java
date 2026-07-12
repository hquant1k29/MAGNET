public class GPTCloneBench  {

public String inputStreamToString (InputStream is) throws IOException  {
	
    ByteArrayOutputStream result = new ByteArrayOutputStream();
		
    byte[] buffer = new byte[1024];
		
    for (int length;
		 (length = is.read(buffer)) != -1;
		 )  {
		
        result.write(buffer, 0, length);
			
    
		}
    return result.toString("UTF-8");
		

	}


}