public class GPTCloneBench  {

 public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("java.io.tmpdir");
		
    Random rand = new Random();
		
    int randomInt = 100 + rand.nextInt(1000);
		
    File tempDir = new File(baseTempPath + File.separator + "TempDirectory_" + randomInt);
		
    
    if(!tempDir.exists()) {
		
        tempDir.mkdirs();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}