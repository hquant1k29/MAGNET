public class GPTCloneBench  {

  private void addFolderToZip(String path, String srcFolder, ZipOutputStream zip) throws IOException  {
	
        File directory = new File(srcFolder);
		
        if(directory.list().length == 0)  {
		
            addFileToZip(path, directory.getPath(), zip, true);
			
        
		} else  {
		
            for(String fileName : directory.list())  {
			
                String folderPath = path.equals("") ? directory.getName() : path + "/" + directory.getName();
				 
                addFileToZip(folderPath, srcFolder + "/" + fileName, zip, false);
				
            
			}
        
		}

	}


}