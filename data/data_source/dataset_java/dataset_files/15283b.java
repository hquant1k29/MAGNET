public class GPTCloneBench  {

public static File createTempDir()  {
	
    String tempDir = System.getProperty("java.io.tmpdir");
		
    long nanoTime = System.nanoTime();
		
    File directory = new File(tempDir + File.separator + "tempDir" + Long.toString(nanoTime));
		
    if (!directory.exists())  {
		
        directory.mkdir();
			
    
		}
    directory.deleteOnExit();
		
    return directory;
		

	}


}