public class GPTCloneBench  {

 public String getInput (String filename)  {
	
    try  {
		
        FileInputStream fis = new FileInputStream(filename);
			
        Scanner scanner = new Scanner(fis);
			
        String result = scanner.nextLine();
			
        scanner.close();
			
        return result;
			
    
		} catch (IOException e)  {
		
    
		}
    return null;
		

	}


}