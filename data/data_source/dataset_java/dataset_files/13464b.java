public class GPTCloneBench  {

 public static void main(String... a)  {
	
    System.out.print("Input your text: ");
		
    Scanner sc = new Scanner(System.in);
		
    String str = sc.nextLine();
		
    int[] count = new int[256];
		
    for (char c : str.toCharArray())  {
		
        count[c]++;
			
    
		}
    for (int i = 0;
		 i < 256;
		 ++i)  {
		
        if (count[i] > 0)  {
			
            System.out.println((char) i + " is repeated " + count[i] + " times.");
				
        
			}
    
		}

	}


}