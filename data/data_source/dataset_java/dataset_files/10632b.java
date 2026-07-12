public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    long count;
		
    try (BufferedReader br = new BufferedReader(new InputStreamReader(is)))  {
		
        count = br.lines().count();
			
    
		}
    return count;
		

	}


}