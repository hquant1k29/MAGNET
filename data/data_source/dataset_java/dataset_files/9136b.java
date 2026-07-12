public class GPTCloneBench  {

public static File createTempDir()  {
	
    final String baseTempPath = System.getProperty("java.io.tmpdir");
		
    final String randomFileName = UUID.randomUUID().toString();
		
    File tempDir = new File(baseTempPath + File.separator + "tempDir" + randomFileName);
		
    tempDir.mkdir();
		
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}