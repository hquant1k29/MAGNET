public class GPTCloneBench  {

 public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("user.dir");
		
    Random rand = new Random();
		
    int randomInt = rand.nextInt();
		
    File tempDir = new File(baseTempPath + File.separator + "Temp_" + randomInt);
		
    
    if(!tempDir.exists()) {
		
        tempDir.mkdirs();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}