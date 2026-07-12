public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    try  {
		
        byte[] encoded = Files.readAllBytes(Paths.get("file.txt"));
			
        String content = new String(encoded);
			
        System.out.println(content);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}