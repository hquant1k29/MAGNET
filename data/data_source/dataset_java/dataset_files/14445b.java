public class GPTCloneBench  {

 public static int countLines(File input) throws IOException  {
	
    try (Stream<String> lines = Files.lines(input.toPath()))  {
		
        return (int) lines.count();
			
    
		}

	}


}