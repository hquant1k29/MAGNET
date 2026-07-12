public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    return new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))
      .lines()
      .collect(Collectors.joining("\n"));
		

	}


}