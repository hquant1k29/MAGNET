public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	
        int lineNumber = 0;
		
        try (Stream<String> stream = new BufferedReader(new InputStreamReader(is)).lines()) {
		
            lineNumber = (int) stream.count();
			
        
		}
        return lineNumber;
		

	}


}