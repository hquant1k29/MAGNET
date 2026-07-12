public class GPTCloneBench  {

 
public static File createTempDir()  {
	
    File baseDir = new File(System.getProperty("user.home"));
		
    String baseName = System.nanoTime() + "-";
		
    for(int counter = 0;
		 counter < TEMP_DIR_ATTEMPTS;
		 counter++)  {
		
        File tempDir = new File(baseDir, baseName + new Random().nextInt(1000));
			
        if(tempDir.mkdir())  {
			
            return tempDir;
				
        
			}
    
		}
    throw new IllegalStateException("Failed to create directory");
		

	}


}