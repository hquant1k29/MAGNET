public class GPTCloneBench  {

public static void main(String... a) {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
    System.out.print("Enter the String: ");
		
    String str = reader.readLine();
		
        
    int[] array = new int[256];
		
        
    for (char c : str.toCharArray()) {
		
        array[c]++;
			
    
		}
        
    for(int i = 0;
		 i<256;
		 i++)  {
		
        if (array[i] > 0) {
			
            System.out.print((char)i+(array[i] > 1 ? array[i] : ""));
				
        
			}
    
		}

	}


}