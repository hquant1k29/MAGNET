public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	int count = 1;
		
	InputStreamReader isr = new InputStreamReader (new FileInputStream (input));
		
	int currentChar;
		
	while ((currentChar = isr.read ()) != - 1)
	    count += currentChar == '\n' ? 1 : 0;
		
	isr.close ();
		
	return count;
		

	}


}