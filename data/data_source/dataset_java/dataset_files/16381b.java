public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	
        int lineNumber = 0;
		
        try (Scanner scanner = new Scanner(is))  {
		
            while (scanner.hasNextLine()) {
			
                scanner.nextLine();
				
                lineNumber++;
				 
            
			}
        
		}
        return lineNumber;
		

	}


}