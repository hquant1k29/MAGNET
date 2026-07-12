public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    try (Scanner scanner = new Scanner(input))  {
		
        int count = 0;
			
        while (scanner.hasNextLine())  {
			
            scanner.nextLine();
				
            count++;
				
        
			}
        return count;
			
    
		}

	}


}