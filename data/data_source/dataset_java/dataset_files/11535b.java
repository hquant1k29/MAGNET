public class GPTCloneBench  {

public static File createTempDir()  {
	
    String baseTempPath = System.getProperty("java.io.tmpdir");
		
    String processId = ManagementFactory.getRuntimeMXBean().getName();
		
    File tempDir = new File(baseTempPath + File.separator + "tempDir" + processId );
		
    if (!tempDir.exists())
        tempDir.mkdir();
		
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}