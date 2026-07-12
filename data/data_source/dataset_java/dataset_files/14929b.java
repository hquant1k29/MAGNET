public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "HelloWorld";
		
    int [] freq = new int[256];
		    for (char ch : name.toCharArray())  {
		
        freq[ch]++;
			
    
		}
    
    for(int i = 0;
		 i < 256;
		 i++)
        if(freq[i] > 1)
            System.out.println((char)i + ":" + freq[i]);
		

	}


}