public class GPTCloneBench  {

 
public static File createTempDir()  {
	
    File baseDir = new File(System.getProperty("user.home"));
		
    String baseName = UUID.randomUUID().toString();
		
    for(int i = 0;
		 i < TEMP_DIR_ATTEMPTS;
		 i++)  {
		
        File tempDir = new File(baseDir, baseName + i);
			
        if(tempDir.mkdir())  {
			
            return tempDir;
				
        
			}
    
		}
    throw new RuntimeException("Failed to create directory");
		

	}


}