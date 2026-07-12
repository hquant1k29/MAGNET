public class GPTCloneBench  {

public String inputStreamToString (InputStream stream) throws IOException  {
	
    String result = new BufferedReader(new InputStreamReader(stream))
      .lines().collect(Collectors.joining("\n"));
		
    return result;
		

	}


}