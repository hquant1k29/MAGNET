public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    try  {
		
        Files.lines(Paths.get("file.txt")).forEach(System.out::println);
			
    
		} catch(IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}