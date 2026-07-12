public class GPTCloneBench  {

public static int countLines (File input) throws IOException  {
	
    int count = 0;
		
    try (InputStream is = new FileInputStream (input))  {
		
        input.open();
			
        while (true)  {
			
            int aChar = is.read();
				
            if (aChar == -1)  {
				
                break;
					
            
				}
            count += aChar == '\n' ? 1 : 0;
				 
        
			}
    
		}
    return count;
		

	}


}