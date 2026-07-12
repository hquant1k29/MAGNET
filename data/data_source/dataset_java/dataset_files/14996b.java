public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    try (LineIterator it = FileUtils.lineIterator(input, "UTF-8"))  {
		
        int count = 0;
			
        while (it.hasNext())  {
			
            it.nextLine();
				
            count++;
				
        
			}
        return count;
			
    
		}

	}


}