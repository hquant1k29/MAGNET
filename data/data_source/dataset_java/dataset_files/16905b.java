public class GPTCloneBench  {

 public static void main (String h [])  {
	
    new java.util.Scanner(System.in)
        .tokens()
        .mapToInt(Integer::parseInt)
        .filter(n -> n > 0)
        .foreach(decimal ->  {
		
            String binary = Integer.toBinaryString(decimal);
			
            System.out.println ("binary is:" + binary);
			
        
		});
		

	}


}