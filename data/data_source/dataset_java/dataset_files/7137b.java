public class GPTCloneBench  {

 public static void main (String h [])  {
	
    Scanner sc = new Scanner (System.in);
		
    int decimal = sc.nextInt ();
		
    List<Integer> binaryList = new ArrayList<>();
		
    if (decimal <= 0)  {
		
        System.out.println ("Please Enter more than 0");
			
    
		} else  {
		
        while (decimal > 0)  {
			
            binaryList.add(decimal % 2);
				
            decimal = decimal / 2;
				
        
			}
        Collections.reverse(binaryList);
			
        String binary = binaryList.toString();
			
        System.out.println ("binary is:" + binary);
			
    
		}

	}


}