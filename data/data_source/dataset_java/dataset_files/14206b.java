public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    try(Scanner scanner = new Scanner(is))  {
		
        long count = 0;
			
        while(scanner.hasNextLine())  {
			
            scanner.nextLine();
				
            count++;
				
        
			}
        return count;
			
    
		}

	}


}