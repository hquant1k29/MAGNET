public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    try (BufferedReader reader = Files.newBufferedReader(input.toPath()))  {
		
        return (int) reader.lines().count();
			
    
		}

	}


}