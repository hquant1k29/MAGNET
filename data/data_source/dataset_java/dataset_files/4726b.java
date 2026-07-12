public class GPTCloneBench  {

	public String getInput (String filename)  {
	
    BufferedReader infile = null;
		
    try  {
		
        FileInputStream fstream = new FileInputStream(filename);
			 
        infile = new BufferedReader(new InputStreamReader(fstream));
			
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