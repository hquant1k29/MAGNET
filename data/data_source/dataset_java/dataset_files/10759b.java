public class GPTCloneBench  {

public void copyFolder(File sourceFolder, File destinationFolder) throws IOException  {
	
    if (!destinationFolder.exists()) destinationFolder.mkdirs();
		
    for (File sourceFile : sourceFolder.listFiles())  {
		
        File destinationFile = new File(destinationFolder, sourceFile.getName());
			
        Files.copy(sourceFile.toPath(), destinationFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
			
    
		}

	}


}