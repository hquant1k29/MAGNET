public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    File file = new File("file.txt");
		
    StringBuilder output = new StringBuilder ();
		
    try (Scanner sc = new Scanner(file))  {
		
        while (sc.hasNextLine())  {
			
            output.append(sc.nextLine());
				
        
			}
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace();
			
    
		}
    System.out.println(output.toString());
		

	}


}