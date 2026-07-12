public class GPTCloneBench  {

	public String getInput (String filename)  {
	
    Scanner scanner = null;
		
    try  {
		
        scanner = new Scanner(new File(filename));
			
        String response = scanner.nextLine();
			
        return response;
			
    
		} catch (IOException e)  {
		
    
		} finally  {
		
        scanner.close();
			
    
		}
    return null;
		

	}


}