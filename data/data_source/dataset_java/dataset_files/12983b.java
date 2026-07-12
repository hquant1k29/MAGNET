 public class Main  {

    public static void main(String[] args)  {
	
        Scanner s = new Scanner(System.in);
		
        String input = s.nextLine();
		
        try  {
		
            Double result = new BigDecimal(input).doubleValue();
			
            System.out.println("result = " + result);
			
        
		} catch (NumberFormatException e)  {
		
            System.out.println("Not a Number");
			
        
		}
    
	}

}
