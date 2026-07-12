public class GPTCloneBench  {

 public static File createTempDir()  {
	
    String baseTempPath = System.getenv("TEMP");
		
    Random rand = new Random();
		
    int randomInt = 1 + rand.nextInt(100);
		
    File tempDir = new File(baseTempPath + File.separator + "TEMPDIR" + randomInt);
		
    
    if(!tempDir.exists()) {
		
        tempDir.mkdirs();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}