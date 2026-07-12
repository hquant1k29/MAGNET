public class GPTCloneBench  {

  private void addFolderToZip(String path, String srcFolder, ZipOutputStream zip) throws IOException  {
	
        File folder = new File(srcFolder);
		
        if(folder.list().length == 0)  {
		
            addFileToZip(path, srcFolder, zip, true);
			
        
		} else  {
		
            for(String fileName : folder.list())  {
			
                String folderPath;
				
                if(path.equals(""))  {
				
                    folderPath = folder.getName();
					
                
				} else  {
				
                    folderPath = path + "/" + folder.getName();
					 
                
				}
                addFileToZip(folderPath, srcFolder +"/" + fileName, zip, false);
				
            
			}
        
		}

	}


}