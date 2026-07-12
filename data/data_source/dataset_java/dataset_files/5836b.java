public class GPTCloneBench  {

public static void main (String [] args)  {
	
    InputStream is = StringFromFileFast.class.getResourceAsStream ("file.txt");
		
    InputStreamReader input = new InputStreamReader (is);
		
    final int CHARS_PER_PAGE = 5000;
		
    final char [] buffer = new char [CHARS_PER_PAGE];
		
    StringBuilder output = new StringBuilder (CHARS_PER_PAGE);
		
    try  {
		
        int read;
			
        do {
			
            read = input.read (buffer, 0, buffer.length);
				
            output.append (buffer, 0, read);
				
        
			}while(read != -1);
			
    
		} catch (IOException ignore)  {
		
    
		}
    String text = output.toString ();
		
    System.out.println (text);
		

	}


}