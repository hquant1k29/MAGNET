public class GPTCloneBench  {

public static void countString (String str)  {
	
    char[] letters = str.toCharArray();
		
    Arrays.sort(letters);
		
    int count = 1;
		
    for(int i = 1;
		 i < letters.length;
		 i++) {
		
        if(letters[i] != letters[i - 1]) {
			
            System.out.println("Number of Occurrence of '" + letters[i - 1] + "' is: " + count);
				
            count = 0;
				
        
			}
        count++;
			
    
		}
    System.out.println("Number of Occurrence of '" + letters[letters.length - 1] + "' is: " + count);
		

	}


}