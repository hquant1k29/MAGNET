 public class Main  {

    public static void main(String[] args)  {
	
        Scanner scanner = new Scanner(System.in);
		
        try  {
		
            Double result = stream(scanner.nextLine().split("\\s"))
                                        .mapToDouble(Double::parseDouble)
                                        .findFirst()
                                        .getAsDouble();
			
            System.out.println("result = " + result);
			
        
		} catch (NumberFormatException e)  {
		
            System.out.println("Not a Number");
			
        
		}
    
	}

}
