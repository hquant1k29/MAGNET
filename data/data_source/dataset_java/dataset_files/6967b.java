public class GPTCloneBench  {

 public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("java.io.tmpdir");
		
    Random rand = new Random();
		
    int randomInt = rand.nextInt(100000);
		
    File tempDir = new File(baseTempPath + File.separator + "tempFiles" + randomInt);
		
    
    if(!tempDir.exists()) {
		
        tempDir.mkdirs();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}