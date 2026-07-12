public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	int count = 0;
		
	FileInputStream fis = new FileInputStream (input);
		
	for (int currentByte;
		 (currentByte = fis.read ()) != - 1;
		 )  {
		
	    if (currentByte == '\n') count++;
			
	
		}
	fis.close ();
		
	return count + 1;
		

	}


}