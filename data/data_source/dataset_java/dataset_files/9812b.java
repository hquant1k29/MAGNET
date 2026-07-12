public class GPTCloneBench  {

static long countLines (InputStream is) throws IOException  {
	
    try (BufferedReader br = new BufferedReader (new InputStreamReader (is)))  {
		
        int ln = 0;
			
        while (br.readLine () != null)  {
			
            ln++;
				
        
			}
        return ln;
			
    
		}

	}


}