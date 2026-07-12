public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    BufferedReader br = new BufferedReader(new InputStreamReader(is));
		
    return br.lines().filter(line -> !line.isEmpty()).count();
		

	}


}