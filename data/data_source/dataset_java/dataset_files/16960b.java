public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
		
    StringWriter writer = new StringWriter();
		
    char[] buffer = new char[1024];
		
    for (int length;
		 (length = reader.read(buffer)) != -1;
		)  {
		
        writer.write(buffer, 0, length);
			
    
		}
    return writer.toString();
		

	}


}