public class GPTCloneBench  {

 public static File createTempDir()  {
	 
    Path filePath = Paths.get(System.getProperty("java.io.tmpdir"));
		 
    String baseName = System.currentTimeMillis() + "-";
		 
    for (int attempt = 0;
		 attempt < TEMP_DIR_ATTEMPTS;
		 attempt++)  {
		 
        String dirName = String.format(baseName + "%d", attempt);
			 
        File tempDirFile = filePath.resolve(dirName).toFile();
			 
        if (tempDirFile.mkdir())  {
			 
            return tempDirFile;
				 
        
			}
    
		}
    throw new IllegalStateException("Failed to create directory within " + 
        TEMP_DIR_ATTEMPTS + " attempts (tried " + baseName + "0 to " + 
        baseName + (TEMP_DIR_ATTEMPTS - 1) + ')');
		 

	} 


}