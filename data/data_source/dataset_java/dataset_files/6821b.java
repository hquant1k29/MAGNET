public class GPTCloneBench  {

public static void main (String [] args) throws IOException {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream("bigAlternate.jar"))) {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("less information here".getBytes());
			
        zos.closeEntry();
			
        zos.putNextEntry(new ZipEntry("massiveFile.out"));
			
        IntStream.range(0, 10000000).forEach(i ->  {
			
            try  {
				
                zos.write((int) (Math.round(Math.random() * 100) + 20));
					
            
				} catch (IOException ex)  {
				
                ex.printStackTrace();
					
            
				}
        
			});
			
        zos.closeEntry();
			
    
		}

	}


}