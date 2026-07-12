public class GPTCloneBench  {

public static File createTempDir()  {
	
    String baseDirPath = System.getProperty("java.io.tmpdir");
		
    Random random = new Random();
		
    File tempDir;
		
    do  {
		
        tempDir = new File(baseDirPath, RandomStringUtils.randomAlphabetic(10));
			
    
		} while(tempDir.exists());
		
    tempDir.mkdir();
		
    return tempDir;
		

	}


}