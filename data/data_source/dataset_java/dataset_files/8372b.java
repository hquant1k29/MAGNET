public class GPTCloneBench  {

  private void addFolderToZip(String srcPath, String folderPath, ZipOutputStream zip) throws IOException  {
	
        File directory = new File(folderPath);
		
        if(directory.list().length == 0)  {
		
            addFileToZip("", folderPath, zip, true);
			
        
		} else  {
		
            for(String fileName : directory.list())  {
			
                String folderName;
				
                if(srcPath.equals(""))  {
				
                    folderName = directory.getName();
					
                
				} else  {
				
                    folderName = srcPath + "/" + directory.getName();
					
                
				}
                addFileToZip(folderName, folderPath + "/" + fileName, zip, false);
				
            
			}
        
		}

	}


}