public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    return new BufferedReader(new InputStreamReader(is))
        .lines().parallel().count();
		

	}


}