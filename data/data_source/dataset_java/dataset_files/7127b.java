public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream("big.jar"))) {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("not too much in here".getBytes(StandardCharsets.UTF_8));
			
        zos.closeEntry();
			
        zos.putNextEntry(new ZipEntry("massiveFile.out"));
			
        for(int i = 0;
			 i < 10000000;
			 i++)  {
			
            zos.write((int) (Math.random() * 100) + 30);
				
        
			}
        zos.closeEntry();
			
    
		}

	}


}