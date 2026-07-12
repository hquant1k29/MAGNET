public class GPTCloneBench  {

public String getInput (String filename)  {
	
    try  {
		
        return Files.lines(Paths.get(filename)).findAny().orElse(null);
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}