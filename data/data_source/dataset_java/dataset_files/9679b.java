public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    File dir = new File (".");
		
    String sourcePath = dir.getCanonicalPath () + File.separator + "Code.txt";
		
    String destPath = dir.getCanonicalPath () + File.separator + "Dest.txt";
		
    transferCopy(sourcePath, destPath);
		

	}


}