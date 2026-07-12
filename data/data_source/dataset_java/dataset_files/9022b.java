public class GPTCloneBench  {

 public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("user.home");
		
    Random rand = new Random();
		
    int randomInt = 1 + rand.nextInt(1000);
		
    File tempDir = new File(baseTempPath + File.separator + "temp_" + randomInt);
		
    
    if(!tempDir.exists()) {
		
        tempDir.mkdirs();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}