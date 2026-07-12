public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        FileInputStream fis = new FileInputStream(input);
		
        int b;
		
        while((b = fis.read()) != -1 ) {
		
            if(b == '\n')
                count++;
			
        
		}
        fis.close();
		
        return ++count;
		

	}


}