public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        Path path = Paths.get(input.getPath());
		
        Stream<String> lines = Files.lines(path);
		
        for(String line : (Iterable<String>)lines::iterator) {
		
            count++;
			
        
		}
        lines.close();
		
        return count;
		

	}


}