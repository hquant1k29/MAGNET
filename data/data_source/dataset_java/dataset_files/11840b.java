public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	BufferedReader br = new BufferedReader (new FileReader (input));
		
	String line;
		
	int count = 0;
		
	while ((line = br.readLine ()) != null)
	    count += 1;
		
	br.close ();
		    
	return count;
		

	}


}