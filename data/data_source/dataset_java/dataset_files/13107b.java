public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    RandomAccessFile source = new RandomAccessFile("Code.txt", "r");
		
    RandomAccessFile dest = new RandomAccessFile("Dest.txt", "rw");
		
    dest.seek(dest.length());
		
    byte[] buffer = new byte[1024];
		
    int bytesRead;
		
    while ((bytesRead = source.read(buffer)) != -1)  {
		
        dest.write(buffer, 0, bytesRead);
			
    
		}
    source.close();
		
    dest.close();
		

	}


}