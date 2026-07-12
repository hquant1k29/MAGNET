public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream("big.jar"))) {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("not too much in here".getBytes());
			
        zos.putNextEntry(new ZipEntry("superlargeFile.out"));
			
        byte[] bytes = new byte[10000000];
			
        for(int i = 0;
			 i < 10000000;
			 i++)  {
			
            bytes[i] = (byte) ((int) (Math.random() * 100) + 20);
				
        
			}
        zos.write(bytes);
			
    
		}

	}


}