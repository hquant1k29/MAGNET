public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int number = 2345;
		
    number = Math.min (3999, Math.max (1, number));
		
    StringBuilder asRomanNumerals = new StringBuilder();
		
    String [] RN =  {
		"I", "V", "X", "L", "C", "D", "M"
		};
    int i = 0;
		
    while (number > 0)  {
		
        switch (number % 10)  {
			
            case 1 :
                asRomanNumerals.insert(0, RN [i]);
				
                break;
				
            case 2 :
                asRomanNumerals.insert(0, RN [i] + RN [i]);
				
                break;
				
            case 3 :
                asRomanNumerals.insert(0, RN [i] + RN [i] + RN [i]);
				
                break;
				
            case 4 :
                asRomanNumerals.insert(0, RN [i] + RN [i + 1]);
				
                break;
				
            case 5 :
                asRomanNumerals.insert(0, RN [i + 1]);
				
                break;
				
            case 6 :
                asRomanNumerals.insert(0, RN [i + 1] + RN [i]);
				
                break;
				
            case 7 :
                asRomanNumerals.insert(0, RN [i + 1] + RN [i] + RN [i]);
				
                break;
				
            case 8 :
                asRomanNumerals.insert(0, RN [i + 1] + RN [i] + RN [i] + RN [i]);
				
                break;
				
            case 9 :
                asRomanNumerals.insert(0, RN [i] + RN [i + 2]);
				
                break;
				
        
			}
        number = (int) number / 10;
			
        i += 2;
			
    
		}
    System.out.println (asRomanNumerals.toString());
		

	}


}