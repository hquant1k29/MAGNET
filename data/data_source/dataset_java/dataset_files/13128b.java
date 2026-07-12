public class GPTCloneBench  {

public static void main(String [] args)  {
	
    System.out.println ("Enter your username, age, and sex in that order: ");
		
    Scanner s = new Scanner(System.in);
		
    String uName, sex;
		
    int age;
		
    while ((uName = s.nextLine()).length() < 6)  {
		
        System.out.println("Enter a valid username. User name must contain 6 characters. Enter again: ");
			
    
		}    System.out.println ("Username accepted: " + uName);
		
    while ((age = s.nextInt()) < 0 || age > 100)  {
		
        System.out.println ("Enter valid age between 0 and 100: ");
			
    
		}
    System.out.println ("Age accepted: " + age);
		
    s.nextLine();
		 // Consume newline
    while (!"male".equalsIgnoreCase(sex = s.nextLine()) && !"female".equalsIgnoreCase(sex))  {
		
        System.out.println("Enter valid sex (either male or female): ");
			
    
		}
    System.out.println ("Sex accepted: " + sex);
		

	}


}