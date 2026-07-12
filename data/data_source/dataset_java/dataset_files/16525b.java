public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    try (Stream<String> stream = new BufferedReader(new InputStreamReader(inputStream)).lines())  {
		
      return stream.collect(Collectors.joining("\n"));
			
    
		}

	}


}