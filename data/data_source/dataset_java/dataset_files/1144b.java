public class GPTCloneBench  {

private void addFolderToZip (String path, String srcFolderName, ZipOutputStream zip) throws IOException  {
	
    File srcFolder = new File (srcFolderName);
		
    if (srcFolder.list ().length == 0)  {
		
        addFileToZip (path, srcFolderName, zip, true);
			
    
		} else  {
		
        for (String fileName : srcFolder.list ())  {
			
            if (path.equals (""))  {
				
                addFileToZip (srcFolder.getName (), srcFolderName + "/" + fileName, zip, false);
					
            
				} else  {
				
                addFileToZip (path + "/" + srcFolder.getName (), srcFolderName + "/" + fileName, zip, false);
					
            
				}
        
			}
    
		}

	}


}