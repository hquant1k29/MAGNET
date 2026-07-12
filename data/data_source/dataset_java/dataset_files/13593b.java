public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int number = 2345;
		
    number = Math.min (3999, Math.max (1, number));
		
    String asRomanNumerals = "";
		
    String [] RN =  {
		"I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"
		};
    while (number > 0)  {
		
        int remainder = number % 10;
			
        int pos = findPosition(remainder);
			
        asRomanNumerals = repeat(RN[pos], remainder/5) + asRomanNumerals;
			
        number /= 10;
			
    
		}
    System.out.println(asRomanNumerals);
		

	}


}