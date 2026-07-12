public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	int count = 0;
		
	BufferedInputStream bis = new BufferedInputStream (new FileInputStream (input));
		
	while (bis.read () != - 1)
	    if (bis.read () == '\n') count++;
		
	bis.close ();
		
	return count + 1;
		

	}


}