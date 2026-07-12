public class GPTCloneBench  {

public static File createTempDir ()  {
	
    final String baseTempPath = System.getProperty ("java.io.tmpdir");
		
    SecureRandom rand = new SecureRandom ();
		
    int randomInt = 1 + rand.nextInt ();
		
    File tempDir = new File (baseTempPath + File.separator + "tempDir" + randomInt);
		
    if (tempDir.exists () == false)  {
		
        tempDir.mkdirs ();
			
    
		}
    tempDir.deleteOnExit ();
		
    return tempDir;
		

	}


}