public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	FileInputStream fis = new FileInputStream (input);
		
	int count = 1;
		
	int currentByte;
		
	while ((currentByte = fis.read ()) != - 1)
	    count += currentByte == '\n' ? 1 : 0;
		
	fis.close ();
		
	return count;
		

	}


}