public class GPTCloneBench  {

public String getInput (String filename)  {
	
    BufferedReader infile = null;
		
    try  {
		
        infile = new BufferedReader (new FileReader (filename));
			
        return infile.readLine ();
			
    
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