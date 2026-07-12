public class GPTCloneBench  {

 public static int countLines(File input) throws IOException  {
	
    try (RandomAccessFile raf = new RandomAccessFile(input, "r"))  {
		
        int lines = 0;
			
        long length = raf.length();
			
        for(long i = length - 1;
			 i >= 0;
			 i--)  {
			
            raf.seek(i);
				
            if (raf.readByte() == '\n')  {
				
                lines++;
					
            
				}
        
			}
        return lines;
			
    
		}

	}


}