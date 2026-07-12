public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	FileInputStream fis = new FileInputStream (input);
		
	int count = 1;
		
	byte[] buffer = new byte[1024];
		
	int readBytes;
		
	while ((readBytes = fis.read (buffer)) > 0)  {
		
	    for (int i = 0;
			 i < readBytes;
			 i++)
		if (buffer[i] == '\n') count++;
			
	
		}
	fis.close ();
		
	return count;
		

	}


}