public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    try  {
		
        List<String> allLines = Files.readAllLines(Paths.get("file.txt"));
			
        allLines.forEach(System.out::println);
			
    
		} catch(IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}