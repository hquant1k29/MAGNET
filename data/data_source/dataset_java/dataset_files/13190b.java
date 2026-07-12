public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    InputStream is = new FileInputStream(new File("Code.txt"));
		
    OutputStream os = new FileOutputStream(new File("Dest.txt"), true);
		
    byte[] buffer = new byte[1024];
		
    int length;
		
    while ((length = is.read(buffer)) > 0)  {
		
        os.write(buffer, 0, length);
			
    
		}
    is.close();
		
    os.close();
		

	}


}