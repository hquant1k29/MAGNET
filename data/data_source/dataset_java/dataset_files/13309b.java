public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int number = 2345;
		
    number = Math.min (3999, Math.max (1, number));
		
    String asRomanNumerals = "";
		
    String [] RN =  {
		"M", "D", "C", "L", "X", "V", "I"
		};
    int i = 6;
		
    while (number > 0)  {
		
        int remainder = number % 10;
			
        if (remainder < 4)  {
			
            asRomanNumerals = repeat(RN[i], remainder) + asRomanNumerals;
				
        
			} else if (remainder < 9)  {
			
            asRomanNumerals = RN[i-remainder+4] + asRomanNumerals;
				
        
			} else  {
			
            asRomanNumerals = RN[i] + RN[i-2] + asRomanNumerals;
				
        
			}
        number /= 10;
			
        i -= 2;
			
    
		}
    System.out.println(asRomanNumerals);
		

	}


}