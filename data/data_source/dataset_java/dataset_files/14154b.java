public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
		

	}


}