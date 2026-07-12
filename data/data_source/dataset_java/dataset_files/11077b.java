public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int number = 2345;
		
    number = Math.min (3999, Math.max (1, number));
		
    String asRomanNumerals = "";
		
    String [] RN =  {
		"I", "V", "X", "L", "C", "D", "M"
		};
    while (number > 0)  {
		
        int remainder = number % 10;
			
        int i = findPosition(remainder);
			
        asRomanNumerals = repeat(RN[i], remainder) + asRomanNumerals;
			
        number /= 10;
			
    
		}
    System.out.println(asRomanNumerals);
		

	}


}