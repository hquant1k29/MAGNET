public class GPTCloneBench  {

 public void unzip ()  {
		try  {
		
        FileInputStream fIn = new FileInputStream (_zipFile);
			
        ZipInputStream zIn = new ZipInputStream (fIn);
			
        ZipEntry zEntry = null;
			
        while ((zEntry = zIn.getNextEntry ()) != null)  {
			
            Log.v ("Decompress", "Unzipping " + zEntry.getName ());
				
            if (zEntry.isDirectory ())  {
				
                _dirChecker (zEntry.getName ());
					
            
				} else  {
				
                FileOutputStream fOut = new FileOutputStream (_location + zEntry.getName ());
					
                BufferedOutputStream buffOutStream = new BufferedOutputStream (fOut);
					
                byte [] buffer = new byte [1024];
					
                int dataRead;
					
                while((dataRead = zIn.read (buffer)) != -1) {
					
                    buffOutStream.write(buffer, 0, dataRead);
						
                
					}
                buffOutStream.flush();
					
                buffOutStream.close();
					
                zIn.closeEntry();
					
                fOut.close();
					
            
				}
        
			}
        zIn.close();
			
        Log.d ("Unzip", "Unzipping complete. path :  " + _location);
			
    
		} catch (Exception e)  {
		
        Log.e ("Decompress", "unzip", e);
			
        Log.d ("Unzip", "Unzipping failed");
			
    
		}

	}


}