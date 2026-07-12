public class GPTCloneBench  {

 private void addFolderToZip(String path, String srcFolder, ZipOutputStream zip) throws IOException  {
	
    File directory = new File(srcFolder);
		
    if(directory.listFiles().length == 0)  {
		
        addFileToZip(path, srcFolder, zip, true);
			
    
		} else  {
		
        for(File file : directory.listFiles())  {
			
            String srcPath = srcFolder + "/" + file.getName();
				
            addFileToZip(path.isEmpty() ? directory.getName() : path + "/" + directory.getName(), srcPath, zip, false);
				
        
			}
    
		}

	}


}