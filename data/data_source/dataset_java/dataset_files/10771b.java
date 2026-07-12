public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	
        long lineCount = 0;
		
        Scanner sc = new Scanner(is);
		
        while(sc.hasNextLine())  {
		
            lineCount++;
			
            sc.nextLine();
			
        
		}
        return lineCount;
		

	}


}