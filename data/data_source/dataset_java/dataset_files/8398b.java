public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    try (BufferedReader br = new BufferedReader(new FileReader(input)))  {
		
        int count = 0;
			
        while (br.readLine() != null) count++;
			
        return count;
			
    
		}

	}


}