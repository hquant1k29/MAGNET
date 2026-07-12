public class GPTCloneBench  {

 public static File createTempDir()  {
	 
    String systemTempDir = System.getProperty("java.io.tmpdir");
		 
    String baseDirname = System.currentTimeMillis() + "-";
		 
    try  {
		 
        for (int counter = 0;
			 counter < TEMP_DIR_ATTEMPTS;
			 counter++)  {
			 
            File tempDir = new File(systemTempDir + File.separator + baseDirName + counter);
				 
            if (tempDir.mkdirs())  {
				
                return tempDir;
					 
            
				}
        
			} 
        throw new IllegalStateException(
            "Failed to create directory within " + TEMP_DIR_ATTEMPTS + 
            " attempts (tried " + baseDirName + "0 to " + baseDirName + 
            (TEMP_DIR_ATTEMPTS - 1) + ')');
			 
    
		} catch (Exception ex)  {
		 
        throw ex;
			
    
		} 

	} 


}