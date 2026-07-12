public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    try (BufferedReader reader = new BufferedReader(new FileReader(input)))  {
		
        int lines = 0;
			
        while (reader.readLine() != null) lines++;
			
        return lines;
			
    
		}

	}


}