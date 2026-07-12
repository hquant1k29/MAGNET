 public class Main  {

    public static void main(String[] args)  {
	
        Scanner scanner = new Scanner(System.in);
		
        try  {
		
            Double result = scanner.nextDouble();
			
            System.out.println("result = " + result);
			
        
		} catch (InputMismatchException e)  {
		
            System.out.println("Not a Number");
			
        
		}
    
	}

}
