public class GPTCloneBench  {

public static File createTempDir()  {
	
    String tempDirectoryPath = System.getProperty("java.io.tmpdir");
		
    String timeStamp = new SimpleDateFormat("ddMMyyyy_HHmmss").format(new Date());
		
    File tempDirectory = new File(tempDirectoryPath + File.separator + "tempDir" + timeStamp);
		
    if (!tempDirectory.exists())  {
		
        tempDirectory.mkdir();
			
    
		}
    tempDirectory.deleteOnExit();
		
    return tempDirectory;
		

	}


}