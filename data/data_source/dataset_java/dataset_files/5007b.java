public class GPTCloneBench  {

	public String getInput (String filename)  {
	
    LineNumberReader infile = null;
		
    try  {
		
        infile = new LineNumberReader (new FileReader (filename));
			
        String response = infile.readLine ();
			
        return response;
			
    
		} catch (IOException e)  {
		
    
		} finally  {
		
        try  {
			
            infile.close ();
				
        
			} catch (IOException e)  {
			
        
			}
    
		}
    return null;
		

	}


}