 public class Main  {

    public static void main(String[] args)  {
	
        Scanner scanner = new Scanner(System.in);
		
        try  {
		
            double result = Double.parseDouble(scanner.nextLine());
			
            System.out.println("result = " + result);
			
        
		} catch (NumberFormatException e)  {
		
            System.out.println("Not a Number");
			
        
		}
    
	}

}
