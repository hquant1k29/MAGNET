public class GPTCloneBench  {

  private void addFolderToZip(String path, String srcFolder, ZipOutputStream zip) throws IOException  {
	
        File directory = new File(srcFolder);
		
        if(directory.list().length == 0)  {
		
            addFileToZip(srcFolder, zip, true);
			
        
		} else  {
		
            for(String file : directory.list())  {
			
                String folderPath;
				
                if(path.equals(""))  {
				
                    folderPath = directory.getName() + "/" + file;
					
                
				} else  {
				
                    folderPath = path + "/" + directory.getName() + "/" + file;
					 
                
				}
                addFileToZip(folderPath, srcFolder, zip, false);
				
            
			}
        
		}

	}


}