public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        BufferedReader br = new BufferedReader(new FileReader(input));
		
        while (br.readLine() != null) {
		
            count++;
			
        
		}
        br.close();
		
        return count;
		

	}


}