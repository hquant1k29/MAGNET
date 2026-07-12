public class GPTCloneBench  {

public static void main (String [] args) throws FileNotFoundException  {
	
    Scanner input = new Scanner(new File("file.txt"));
		
    StringBuilder output = new StringBuilder ();
		
    while(input.hasNextLine()) {
		
        output.append(input.nextLine());
			
    
		}
    String text = output.toString ();
		
    System.out.println (text);
		

	}


}