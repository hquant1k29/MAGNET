public class GPTCloneBench  {

 public static File createTempDir()  {
	 
    File tmpDirPath = Paths.get(System.getProperty("java.io.tmpdir")).toFile();
		 
    String dirTemplate = System.currentTimeMillis() + "-%d";
		 
    for (int attempt = 0;
		 attempt < TEMP_DIR_ATTEMPTS;
		 attempt++)  {
		 
        String dirName = String.format(dirTemplate, attempt);
			 
        File tempDirFile = new File(tmpDirPath, dirName);
			 
        if (tempDirFile.mkdir())  {
			 
            return tempDirFile;
				 
        
			}
    
		}
    throw new IllegalStateException("Failed to create directory within " + 
        TEMP_DIR_ATTEMPTS + " attempts (tried " + dirTemplate + "0 to " + 
        dirTemplate + (TEMP_DIR_ATTEMPTS - 1) + ')');
		 

	}


}