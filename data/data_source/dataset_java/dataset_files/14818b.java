public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    try (BufferedReader reader = Files.newBufferedReader(input.toPath()))  {
		
        long lines = reader.lines().count();
			
        return (int) lines;
			
    
		}

	}


}