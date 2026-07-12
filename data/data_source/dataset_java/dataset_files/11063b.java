public class GPTCloneBench  {

private void addFolderToZip(String path, String srcFolder, ZipOutputStream zip) throws IOException  {
	
    File folder = new File(srcFolder);
		
    String[] fileNames = folder.list();
		
    Stream.of(fileNames).forEach(fileName ->  {
		
        String newPath = path.isEmpty() ? folder.getName() : path + "/" + folder.getName();
			
        try  {
			
            addFileToZip(newPath, srcFolder + "/" + fileName, zip, false);
				
        
			} catch (IOException e)  {
			
            e.printStackTrace();
				
        
			}
    
		});
		
    if(fileNames.length == 0) addFileToZip(path, srcFolder, zip, true);
		

	}


}