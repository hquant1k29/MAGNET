public class GPTCloneBench  {

private void addFolderToZip(String path, String srcFolder, ZipOutputStream zip) throws IOException  {
	
    File folder = new File(srcFolder);
		
    String[] fileList = folder.list();
		
    if (fileList != null && fileList.length > 0)  {
		
        for (String s : fileList)  {
			
            addFileToZip(path + "/" + folder.getName(), srcFolder + "/" + s, zip, false);
				
        
			}
    
		} else  {
		
        addFileToZip(path, srcFolder, zip, true);
			
    
		}

	}


}