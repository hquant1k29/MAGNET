public class GPTCloneBench  {

public static int countLines (File input) throws IOException  {
	
    InputStream is = new FileInputStream (input);
		
    int count = 1;
		
    while (true)  {
		
        int aChar = is.read();
			
        if (aChar == -1) break;
			
        count += aChar == '\n' ? 1 : 0;
			
    
		}
    is.close();
		
    return count;
		

	}


}