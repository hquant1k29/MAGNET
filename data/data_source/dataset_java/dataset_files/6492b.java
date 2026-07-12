public class GPTCloneBench  {

public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("java.io.tmpdir");
		
    int randomInt = ThreadLocalRandom.current().nextInt();
		
    File tempDir = new File(baseTempPath + File.separator + "tempDir" + randomInt);
		
    if (!tempDir.exists())  {
		
        tempDir.mkdir();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}