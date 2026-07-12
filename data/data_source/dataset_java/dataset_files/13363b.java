public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    long count = 0;
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(is));
		
    while (reader.readLine() != null) count++;
		
    reader.close();
		
    return count;
		

	}


}