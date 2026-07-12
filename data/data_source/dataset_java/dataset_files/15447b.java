public class GPTCloneBench  {

public static void main (String[] args)  {
	
    System.out.print ("Enter the String: ");
		
    Scanner sc = new Scanner(System.in);
		
    String text = sc.nextLine();
		
    int[] frequency = new int[128];
		
    for (char c : text.toCharArray())   {
		
        frequency[c]++;
			
    
		}
    for (int i = 0;
		 i < frequency.length;
		 i++)  {
		
        if (frequency[i] > 0)
            System.out.print((char) i);
			
    
		}

	}


}