public class GPTCloneBench  {

public static File createTempDir()  {
	
    String baseDir = System.getProperty("java.io.tmpdir");
		
    AtomicInteger counter = new AtomicInteger();
		
    File tempDir = new File(baseDir + File.separator + "tempDir" + counter.getAndIncrement());
		
    tempDir.mkdirs();
		
    tempDir.deleteOnExit();
		
    return tempDir;
		

	}


}