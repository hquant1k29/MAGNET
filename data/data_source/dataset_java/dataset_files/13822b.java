public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	
        try (LineNumberReader lnr = new LineNumberReader(new InputStreamReader(is))) {
		
            String line;
			
            int result = 0;
			
            while ( (line = lnr.readLine()) !=null )  {
			
                result++;
				
            
			}
            return result;
			
        
		}

	}


}