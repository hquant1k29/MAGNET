public class GPTCloneBench  {

 public static File createTempDir()  {
	
    String baseTempPath = System.getenv("TMP");
		
    Random rand = new Random();
		
    long randomLong = Math.abs(rand.nextLong());
		
    File tempDir = new File(baseTempPath + File.separator + "Directory_" + randomLong);
		
    
    if(!tempDir.exists()) {
		
        tempDir.mkdirs();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}