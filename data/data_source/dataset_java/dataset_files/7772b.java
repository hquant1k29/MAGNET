public class GPTCloneBench  {

 public static File createTempDir()  {
	 
    Path tmpDirPath = Paths.get(System.getProperty("java.io.tmpdir"));
		 
    String baseName = System.currentTimeMillis() + "-";
		 
    for (int attemp = 0;
		 attemp < TEMP_DIR_ATTEMPTS;
		 attemp++)  {
		
        String dirName = String.format(baseName + "%d", attemp);
			
        File dirFile = tmpDirPath.resolve(dirName).toFile();
			
        if(dirFile.mkdir())  {
			
            return dirFile;
				
        
			}
    
		}
    throw new IllegalStateException("Failed to create directory within " + 
            TEMP_DIR_ATTEMPTS + " attempts (tried " + baseName + "0 to " + 
            baseName + (TEMP_DIR_ATTEMPTS - 1) + ')');
		 

	}


}