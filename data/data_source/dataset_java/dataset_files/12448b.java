public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String inputString = "MichaelJackson";
		
    int[] count = new int[256];
		
    Arrays.fill(count, 0);
		
    for (int i=0;
		 i<inputString.length();
		 i++)
        count[(int)inputString.charAt(i)]++;
		
    for (int i=0;
		 i<256;
		 i++)
        if (count[i] > 1)
            System.out.printf("%c: %d\n", i, count[i]);
		

	}


}