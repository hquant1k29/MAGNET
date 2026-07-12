public class GPTCloneBench  {

public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("java.io.tmpdir");
		
    String threadName = Thread.currentThread().getName();
		
    File tempDir = new File(baseTempPath + File.separator + "tempDir" + threadName);
		
    if (!tempDir.exists())  {
		
        tempDir.mkdir();
			
    
		}
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}