public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	
        int lineNumber = 0;
		
        try  {
		
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
			
            for(String line;
			 (line = reader.readLine()) != null;
			)  {
			
                lineNumber++;
				
            
			}
        
		} catch (IOException e)  {
		
            e.printStackTrace();
			
        
		}
        return lineNumber;
		

	}


}