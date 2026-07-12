public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        RandomAccessFile raf = new RandomAccessFile(input, "r");
		
        String line;
		
        while((line = raf.readLine()) != null) {
		
            count++;
			
        
		}
        raf.close();
		
        return count;
		

	}


}