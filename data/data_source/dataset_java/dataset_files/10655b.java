public class GPTCloneBench  {

public String getInput (String filename)  {
	
    try  {
		
        return Files.readAllLines(Paths.get(filename)).get(0);
			
    
		} catch (IOException e)  {
		
    
		} 
    return null;
		

	}


}