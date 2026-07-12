public class GPTCloneBench  {

 public static int countLines(File input) throws IOException  {
	
    int count = 0;
		
    char lastChar = '\n';
		
    FileInputStream fis = new FileInputStream(input);
		
    while(fis.available() > 0)  {
		
        char currentChar = (char) fis.read();
			
        if(currentChar == '\n' && lastChar != '\n')  {
			
            count++;
				
        
			}
        lastChar = currentChar;
			
    
		}
    if(lastChar != '\n')  {
		
        count++;
			
    
		}
    fis.close();
		
    return count;
		

	}


}