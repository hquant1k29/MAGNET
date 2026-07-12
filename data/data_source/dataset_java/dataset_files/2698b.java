public class GPTCloneBench  {

 public static void start(String[] args)  {
	
    Scanner capture = new Scanner(System.in);
		
    final int correctLength = 6;
		
    Scanner firstStep = new Scanner(System.in);
		
    System.out.println("Insert your username: ");
		
    String usernameOne = firstStep.nextLine();
		
    if(usernameOne.length() < correctLength)  {
		
        System.out.println("Your username must be at least " + correctLength + " characters in length.");
			
        System.out.println("Please enter again: ");
			
        usernameOne = firstStep.nextLine();
			
    
		}
    System.out.println("Username accepted: " + usernameOne);
		
    Scanner secondStep = new Scanner(System.in);
		
    System.out.println("Insert your age: ");
		
    int age = secondStep.nextInt();
		
    System.out.println("Age accepted: " + age);
		
    Scanner finalStep = new Scanner(System.in);
		
    System.out.println("Insert your gender: ");
		
    String genderInput = finalStep.nextLine();
		
    System.out.println("Gender accepted: " + genderInput);
		

	}


}