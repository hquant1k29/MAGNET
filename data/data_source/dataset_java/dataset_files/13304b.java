public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    try(Stream<String> stream = new BufferedReader(new InputStreamReader(is)).lines())  {
		
        return stream.count();
			
    
		}

	}


}