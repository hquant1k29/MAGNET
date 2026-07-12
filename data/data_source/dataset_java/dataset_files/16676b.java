public class GPTCloneBench  {

 
public static File createTempDir()  {
	
    String baseDirPath = System.getProperty("java.io.tmpdir");
		
    Random random = new Random();
		
    File tempDir;
		
    int attempts = 0;
		
    do  {
		
        tempDir = new File(baseDirPath, Integer.toString(random.nextInt(Integer.MAX_VALUE)));
			
        attempts += 1;
			
    
		} while(tempDir.exists() && attempts < TEMP_DIR_ATTEMPTS);
		
    tempDir.mkdir();
		
    return tempDir;
		

	}


}