public class GPTCloneBench  {

 
public String getName(String value)  {
	
    int number = Integer.parseInt(value);
		
    number = Math.min(number, 999);
		
    String strUnits = number % 100 >= 20 ? TOKENS[(number / 10 - 2)] : unitProcessor.getName(number % 20);
		
    return (number%100 != 0)?UNION_SEPARATOR+strUnits:"";
		

	}


}