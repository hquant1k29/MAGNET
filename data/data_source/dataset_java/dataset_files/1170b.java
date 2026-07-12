public class GPTCloneBench  {

public static String validWord (Scanner input, Scanner words)  {
	
    String word = "";
		
    String name = input.next ();
		
    String tmp = "";
		
    boolean test = false;
		
    while (words.hasNext ())  {
		
        word = words.next ();
			
        tmp += word + " ";
			
        if (name.equalsIgnoreCase (word))  {
			
            test = true;
				
            break;
				
        
			} else  {
			
            test = false;
				
        
			}
    
		}
    if (! test)  {
		
        System.out.println ("Word not found");
			
        word = validWord (input, new Scanner (tmp));
			
    
		}
    return word;
		

	}


}