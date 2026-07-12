public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] numbers =  {
		0,9,19,21,28,71,72,80,81,89,90,91,97,100,101,110,120,200,201,232,999,1000,1001,10000,10001,100000,2000000,3000000000,2147483647
		};
    for (int i = 0;
		 i < numbers.length;
		 i++) {
		
        System.out.println ("*** " + FrenchNumberToWords.convert (numbers[i]));
			
    
		}

	}


}