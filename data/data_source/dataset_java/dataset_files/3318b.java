public class GPTCloneBench  {

	public String getInput (String filename)  {
	
    FileInputStream infile = null;
		
    try  {
		
        infile = new FileInputStream (filename);
			
        BufferedReader br=new BufferedReader(new InputStreamReader(infile));
			
        String response = br.readLine ();
			
        return response;
			
    
		} catch (IOException e)  {
		
    
		} finally  {
		
        try  {
			
            br.close ();
				
        
			} catch (IOException e)  {
			
        
			}
    
		}
    return null;
		

	}


}