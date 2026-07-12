public class GPTCloneBench  {

public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("java.io.tmpdir");
		
    long randomLong = new Random().nextLong();
		
    File tempDir = new File(baseTempPath + File.separator + "tempDir" + randomLong);
		
    if (!tempDir.exists())  {
		
        tempDir.mkdir();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}