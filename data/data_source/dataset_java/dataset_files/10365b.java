public class GPTCloneBench  {

public String inputStreamToString(InputStream is) throws IOException  {
	
    StringWriter writer = new StringWriter();
		
    IOUtils.copy(is, writer, "UTF-8");
		
    return writer.toString();
		

	}


}