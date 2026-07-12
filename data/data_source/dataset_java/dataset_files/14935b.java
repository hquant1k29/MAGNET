public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    StringWriter writer = new StringWriter();
		
    IOUtils.copy(inputStream, writer, UTF_8);
		
    return writer.toString();
		

	}


}