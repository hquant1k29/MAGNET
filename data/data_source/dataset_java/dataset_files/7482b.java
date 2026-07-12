public class GPTCloneBench  {

 
public static File createTempDir()  {
	
    File baseDir = new File(System.getProperty("user.dir"));
		
    String baseName = Instant.now().toString();
		
    for(int counter = 0;
		 counter < TEMP_DIR_ATTEMPTS;
		 counter++)  {
		
        File tempDir = new File(baseDir, baseName + counter);
			
        if(tempDir.mkdir())  {
			
            return tempDir;
				
        
			}
    
		}
    throw new IllegalStateException("Failed to create directory");
		

	}


}