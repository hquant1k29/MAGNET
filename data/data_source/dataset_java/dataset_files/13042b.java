public class GPTCloneBench  {

 	static long countLines (InputStream is) throws IOException  {
	
        int lineNumber = 0;
		
        try (BufferedReader bf = new BufferedReader(new InputStreamReader(is)))  {
		
            while (bf.readLine()!= null)  {
			
                lineNumber++;
				
            
			}
            return lineNumber;
			
        
		}

	}


}