public class GPTCloneBench  {

public String inputStreamToString(InputStream inputStream) throws IOException  {
	
    InputStreamReader isr = new InputStreamReader(inputStream);
		
    BufferedReader br = new BufferedReader(isr);
		
    return br.lines().collect(Collectors.joining("\n"));
		

	}


}