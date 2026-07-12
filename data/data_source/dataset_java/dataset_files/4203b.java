public class GPTCloneBench  {

public static void main (String [] args)  {
	
    InputStream is = StringFromFileFast.class.getResourceAsStream ("file.txt");
		
    Reader input = new InputStreamReader (is);
		
    final int CHARS_PER_PAGE = 5000;
		
    char [] buffer = new char [CHARS_PER_PAGE];
		
    StringBuilder output = new StringBuilder (CHARS_PER_PAGE);
		
    try  {
		
        for (int read = input.read (buffer, 0, CHARS_PER_PAGE);
			read != - 1;
			read = input.read (buffer, 0, CHARS_PER_PAGE))  {
			
            output.append (buffer, 0, read);
				
        
			}
    
		} catch (IOException ignore)  {
		
    
		}
    String text = output.toString ();
		
    System.out.println (text);
		

	}


}