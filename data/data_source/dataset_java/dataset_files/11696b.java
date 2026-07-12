public class GPTCloneBench  {

 public String getInput (String filename)  {
	
    try  {
		
        return new Scanner(new File(filename)).nextLine();
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}