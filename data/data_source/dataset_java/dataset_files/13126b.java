public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        Scanner scanner = new Scanner(input);
		
        while(scanner.hasNextLine()) {
		
            scanner.nextLine();
			
            count++;
			
        
		}
        scanner.close();
		
        return count;
		

	}


}