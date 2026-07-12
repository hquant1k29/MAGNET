public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	
        long lineNumber = 0;
		
        try  {
		
            DataInputStream instream = new DataInputStream(is);
			
            BufferedReader bufreader = new BufferedReader(new InputStreamReader(instream));
			
            String line;
			
            while ((line = bufreader.readLine()) != null)  {
			
                lineNumber++;
				
            
			}
        
		} catch (Exception e)  {
		
            e.printStackTrace();
			
        
		}
        return lineNumber;
		

	}


}