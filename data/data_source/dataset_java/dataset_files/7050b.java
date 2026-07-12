public class GPTCloneBench  {

 
public static File createTempDir()  {
	
    File baseDir = new File(System.getProperty("user.dir"));
		
    String baseName = "tempDir-" + System.currentTimeMillis();
		
    for(int counter = 0;
		 counter < TEMP_DIR_ATTEMPTS;
		 counter++)  {
		
        File tempDir = new File(baseDir, baseName + counter);
			
        if(tempDir.mkdir())  {
			
            return tempDir;
				
        
			}
    
		}
    return null;
		

	}


}