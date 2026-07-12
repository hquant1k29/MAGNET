public class GPTCloneBench  {

public String inputStreamToString (InputStream is) throws IOException  {
	
    return new String(is.readAllBytes(), StandardCharsets.UTF_8);
		

	}


}