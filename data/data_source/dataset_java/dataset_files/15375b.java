public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Path filePath = Paths.get("file.txt");
		
    try  {
		
        String content = Files.readString(filePath);
			
        System.out.println(content);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}