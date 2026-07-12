public class GPTCloneBench  {

public static void countString (String str)  {
	
    int[] freq = new int[256];
		
    int length = str.length();
		
    for(int i = 0;
		 i < length;
		 i++)
        freq[str.charAt(i)]++;
		
    for(int i = 0;
		 i < 256;
		 i++)
        if(freq[i] != 0)
            System.out.println("Number of Occurrence of '" + (char)i + "' is: " + freq[i]);
		

	}


}