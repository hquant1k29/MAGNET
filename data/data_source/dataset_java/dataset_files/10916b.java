public class GPTCloneBench  {

public String getInput (String filename)  {
	
    File file = new File(filename);
		
    try (Scanner scanner = new Scanner(file))  {
		
        if (scanner.hasNextLine())  {
			
            return scanner.nextLine();
				
        
			}
    
		} catch(IOException e)  {
		
    
		}
    return null;
		

	}


}