public class GPTCloneBench  {

	public String getInput (String filename)  {
	
    try (BufferedReader infile = new BufferedReader (new FileReader (filename)))  {
		
        String response = infile.readLine ();
			
        return response;
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}