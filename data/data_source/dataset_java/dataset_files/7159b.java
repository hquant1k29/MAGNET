public class GPTCloneBench  {

 
public static File createTempDir()  {
	
    File baseDir = new File (System.getProperty("java.io.tmpdir"));
		
    String baseName = new Date().getTime() + "-";
		
    for (int counter = 0;
		 counter < TEMP_DIR_ATTEMPTS;
		 counter ++)  {
		
        File tempDir = new File (baseDir, RandomStringUtils.randomAlphanumeric(10));
			
        if (tempDir.mkdir())  {
			
            return tempDir;
				
        
			}
    
		}
    return null;
		

	}


}