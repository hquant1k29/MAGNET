public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    byte[] bytes = ByteStreams.toByteArray(inputStream);
		
    return new String(bytes, StandardCharsets.UTF_8);
		

	}


}