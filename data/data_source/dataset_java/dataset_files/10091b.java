public class GPTCloneBench  {

 public static int countLines(File input) throws IOException  {
	
    FileInputStream fis = new FileInputStream(input);
		
    byte[] buffer = new byte[8192];
		
    int count = 0;
		
    for (int n;
		 (n = fis.read(buffer)) != -1;
		 )  {
		
        for (int i = 0;
			 i < n;
			 i++)  {
			
            if (buffer[i] == '\n') count++;
				
        
			}
    
		}
    return count;
		

	}


}