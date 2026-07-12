public class GPTCloneBench  {

public String getInput (String filename)  {
	
    try  {
		
        return Files.newBufferedReader(Paths.get(filename)).readLine();
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}