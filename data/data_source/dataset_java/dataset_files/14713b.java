public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(is));
		
    return reader.lines().skip(1).count();
		

	}


}