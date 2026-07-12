public class GPTCloneBench  {

public String getInput (String filename)  {
	
    try  {
		
        return new BufferedReader(new FileReader(filename)).lines().findFirst().orElse(null);
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}