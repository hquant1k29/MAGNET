public class GPTCloneBench  {

public static File createTempDir()  {
	
    File tmpDir = Files.createTempDirectory(RandomStringUtils.randomAlphabetic(10)).toFile();
		
    tmpDir.delete();
		
    tmpDir.mkdir();
		
    return tmpDir;
		

	}


}