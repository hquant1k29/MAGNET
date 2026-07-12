public class GPTCloneBench  {

public static void main(String args[])  {
	
    Scanner scanner = new Scanner(System.in);
		
    String str = scanner.nextLine();
		
    int[] count = new int[256];
		
    for (char c : str.toCharArray())  {
		
        count[c]++;
			
    
		}
    for (int i = 0;
		 i < 256;
		 i++)  {
		
        if (count[i] > 0)  {
			
            System.out.println("Frequency of " + (char) i + "  is:   " + count[i]);
				
        
			}
    
		}

	}


}