public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    try (Stream<String> stream = Files.lines(Paths.get("file.txt")))  {
		
        stream.forEach(System.out::println);
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}