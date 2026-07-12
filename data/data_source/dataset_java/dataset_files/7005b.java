public class GPTCloneBench  {

public static File createTempDir()  {
	
    String currentDir = new File("").getAbsolutePath();
		
    File baseDir = new File(currentDir);
		
    String baseName = System.currentTimeMillis()+"";
		
    for(int counter = 0;
		 counter < TEMP_DIR_ATTEMPTS;
		 counter++)  {
		
        File tempDir = new File(baseDir,baseName + counter);
			
        if(tempDir.mkdir())  {
			
            return tempDir;
				
        
			}
    
		}
    return null;
		

	}


}