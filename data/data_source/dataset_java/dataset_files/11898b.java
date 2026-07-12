public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        byte[] bytes = Files.readAllBytes(input.toPath());
		
        for(int i=0;
		i<bytes.length;
		i++) {
		
            if(bytes[i] == '\n') count++;
			
        
		}
        return ++count;
		

	}


}