public class GPTCloneBench  {

 public static File createTempDir()  {
	 
    Path sysTempDirPath = Paths.get(System.getProperty("java.io.tmpdir"));
		 
    String templateString = System.currentTimeMillis () + "-%d";
		 
    for (int attempt = 0;
		 attempt < TEMP_DIR_ATTEMPTS;
		 attempt++)  {
		
        String baseName = String.format(templateString, attempt);
			 
        Path tempDirPath = sysTempDirPath.resolve(baseName);
			 
        File tempDir = tempDirPath.toFile();
			 
        if (tempDir.mkdir())  {
			 
            return tempDir;
				 
        
			}
    
		}
    throw new IllegalStateException("Failed to create directory within " + 
        TEMP_DIR_ATTEMPTS + " attempts (tried " + templateString + "0 to " + 
        templateString + (TEMP_DIR_ATTEMPTS - 1) + ')');
		 

	}


}