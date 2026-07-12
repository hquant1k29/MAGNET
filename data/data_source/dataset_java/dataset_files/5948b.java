public class GPTCloneBench  {

private void addFolderToZip (String path, String srcFolder, ZipOutputStream zip) throws IOException  {
	
    File directory = new File (srcFolder);
		
    if (directory.list ().length == 0)  {
		
        addFileToZip (path, srcFolder, zip, true);
			
    
		} else  {
		
        String[] files = directory.list ();
			
        for (String fileName : files)  {
			
            if (path.isEmpty ())  {
				
                addFileToZip (directory.getName (), srcFolder + "/" + fileName, zip, false);
					
            
				} else  {
				
                addFileToZip (path +  "/" + directory.getName (), srcFolder + "/" + fileName, zip, false);
					
            
				}
        
			}
    
		}

	}


}