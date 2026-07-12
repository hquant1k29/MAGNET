public class GPTCloneBench  {

 public static void main(String [] args) throws FileNotFoundException  {
	
    FileReader reader = new FileReader("file.txt");
		
    Scanner sc = new Scanner(reader);
		
    final int CHARS_PER_PAGE = 5000;
		
    StringBuilder output = new StringBuilder(CHARS_PER_PAGE);
		
    while (sc.hasNextLine()) {
		
        output.append(sc.nextLine());
			
    
		}
    String text = output.toString();
		
    System.out.println(text);
		

	}


}