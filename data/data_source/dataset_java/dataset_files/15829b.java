public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    byte[] data = new byte[0];
		
    data = IOUtils.toByteArray(inputStream);
		
    String convertedString = new String(data, Charset.defaultCharset());
		
    return convertedString;
		

	}


}