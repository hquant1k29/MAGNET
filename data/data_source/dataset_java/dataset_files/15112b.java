public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    try  {
		
        String content = new String(Files.readAllBytes(Paths.get("file.txt")));
			
        System.out.println(content);
			
    
		} catch(IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}