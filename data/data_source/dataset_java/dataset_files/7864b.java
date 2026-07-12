public class GPTCloneBench  {

 public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("user.home");
		
    Random rand = new Random();
		
    int randomInt = 100 + rand.nextInt(10000);
		
    File tempDir = new File(baseTempPath + File.separator + "TEMPDIRECTORY" + randomInt);
		
    
    if(!tempDir.exists()) {
		
        tempDir.mkdirs();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}