public class GPTCloneBench  {

public void unzip() throws IOException  {
	
    final ZipFile file = new ZipFile(_zipFile);
		
    final Enumeration<? extends ZipEntry> entries = file.entries();
		
    while (entries.hasMoreElements())  {
		
        final ZipEntry entry = entries.nextElement();
			
        if (entry.isDirectory())  {
			
            System.out.println("Creating Directory:" + _location + "/" + entry.getName());
				
            new File(_location + entry.getName()).mkdir();
				
            continue;
				
        
			}
        try (InputStream in = file.getInputStream(entry);
			 OutputStream out = new FileOutputStream(_location + entry.getName()))  {
			
            IOUtils.copy(in, out);
				
        
			}
    
		}

	}


}