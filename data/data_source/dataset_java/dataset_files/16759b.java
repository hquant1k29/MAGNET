public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    String result = StreamUtils.copyToString(inputStream, StandardCharsets.UTF_8);
		
    return result;
		

	}


}