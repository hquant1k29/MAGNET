public class GPTCloneBench  {

public String getInput (String filename)  {
	
    try  {
		
        return new LineNumberReader(new FileReader(filename)).readLine();
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}