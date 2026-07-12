public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    return CharStreams.toString(new InputStreamReader(
        inputStream, Charsets.UTF_8));
		

	}


}