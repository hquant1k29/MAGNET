public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        FileReader fileReader = new FileReader(input);
		
        int charNum;
		
        while((charNum = fileReader.read())!=-1) {
		
            if(charNum == '\n')
                count++;
			
        
		}
        fileReader.close();
		
        return ++count;
		

	}


}