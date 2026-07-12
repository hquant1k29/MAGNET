public class GPTCloneBench  {

 public static void main(String args[])  {
	
    Scanner inp = new Scanner(System.in);
		
    String str = inp.nextLine();
		
    int[] freq = new int[256];
		
    for (char c : str.toCharArray())  {
		
      freq[c]++;
			
    
		}
    for (int i = 0;
		 i < freq.length;
		 i++)  {
		
      if (freq[i] > 0)
        System.out.println("Frequency of " + (char)i + " is: " + freq[i]);
			
    
		}

	}


}