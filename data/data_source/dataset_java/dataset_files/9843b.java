public class GPTCloneBench  {

public static int countLines (File input) throws IOException  {
	
    InputStream is = new FileInputStream (input);
		
    int count = 0;
		
    while (is.read() != -1)  {
		
        if (is.read() == '\n') count++;
			
    
		}
    is.close();
		
    return count + 1;
		

	}


}