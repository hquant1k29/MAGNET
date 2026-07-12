public class GPTCloneBench  {

public static File createTempDir ()  {
	
    final String baseTempPath = System.getProperty ("java.io.tmpdir");
		
    Random rand = new Random ();
		
    int randomInt = rand.nextInt (1000);
		
    File tempDir = new File (baseTempPath + File.separator + "tempDir" + randomInt);
		
    if (tempDir.exists () == false)  {
		
        tempDir.mkdirs ();
			
    
		}
    tempDir.deleteOnExit ();
		
    return tempDir;
		

	}


}