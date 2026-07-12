public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	int count = 0;
		
	FileReader fr = new FileReader (input);
		
	while (fr.read () != - 1)  {
		
	    count++;
			
	    if (fr.read () == '\n') count++;
			
	
		}
	fr.close ();
		
	return count;
		

	}


}