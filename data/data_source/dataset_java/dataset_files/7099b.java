public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    File file = new File("file.txt");
		
    BufferedReader br;
		
    final int CHARS_PER_PAGE = 5000;
		
    char[] buffer = new char[CHARS_PER_PAGE];
		
    StringBuilder output = new StringBuilder(CHARS_PER_PAGE);
		
    try  {
		
        br =new BufferedReader(new FileReader(file));
			
        for (int read = br.read(buffer, 0, buffer.length);
			 read != -1;
			 read = br.read(buffer, 0, buffer.length))  {
			
            output.append(buffer, 0, read);
				
        
			}
    
		} catch (IOException ignore)  {
		
    
		}
    String text = output.toString();
		
    System.out.println(text);
		

	}


}