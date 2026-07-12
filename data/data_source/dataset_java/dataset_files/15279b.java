public class GPTCloneBench  {

 public static void main (String h [])  {
	
    java.util.stream.Stream.generate(new java.util.Scanner(System.in)::nextInt).filter(n -> n > 0).forEach(
        decimal ->  {
		
            String binary = Integer.toBinaryString(decimal);
			
            System.out.println ("binary is:" + binary);
			
        
		}
    );
		

	}


}