public class GPTCloneBench  {

public static void main (String [] args)  {
	
    List<Long> numbers = Arrays.asList(0L,9L,19L,21L,28L,71L,72L,80L,81L,89L,90L,91L,97L,100L,101L,110L,120L,200L,201L,232L,999L,1000L,1001L,10000L,10001L,100000L,2000000L,3000000000L,2147483647L);
		
    for(Long num: numbers) {
		
        System.out.println ("*** " + FrenchNumberToWords.convert (num));
			
    
		}

	}


}