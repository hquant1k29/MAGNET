public class GPTCloneBench  {

 public static File createTempDir()  {
	
    File rootDir = Paths.get(System.getProperty("java.io.tmpdir")).toFile();
		 
    String templateString = System.currentTimeMillis() + "-%d";
		 
    for (int attempt = 0;
		 attempt < TEMP_DIR_ATTEMPTS;
		 attempt++)  {
		 
        String baseName = String.format(templateString, attempt);
			
        File tempDir = new File(rootDir, baseName);
			 
        if (tempDir.mkdir())  {
			 
            return tempDir;
				 
        
			}
    
		}
    throw new IllegalStateException("Failed to create directory within " +  TEMP_DIR_ATTEMPTS + " attempts (tried " + templateString + "0 to " + templateString + (TEMP_DIR_ATTEMPTS - 1) + ')');
		 

	}


}