public class GPTCloneBench  {

public String getInput (String filename)  {
	
    try (BufferedReader infile = new BufferedReader (new FileReader (filename)))  {
		
        return infile.readLine ();
			
    
		} catch (IOException e)  {
		
    
		} 
    return null;
		

	}


}