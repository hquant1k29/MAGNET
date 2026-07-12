public class GPTCloneBench  {

 public static void main(String[] args)  {
	
    Scanner scanner = new Scanner(System.in);
		
    final int reqd = 6;
		
    Scanner one = new Scanner(System.in);
		
    System.out.println("Input your username: ");
		
    String name = one.nextLine();
		
    if (name.length() < reqd)  {
		
        System.out.println("Username must contain " + reqd + " characters minium");
			
        System.out.println("Input your username again: ");
			
        name = one.nextLine();
			
    
		}
    System.out.println("Username accepted: " + name);
		
    Scanner two = new Scanner(System.in);
		
    System.out.println("Input your age: ");
		
    int age = two.nextInt();
		
    System.out.println("Age accepted: " + age);
		
    Scanner three = new Scanner(System.in);
		
    System.out.println("Input your gender: ");
		
    String gender = three.nextLine();
		
    System.out.println("Gender accepted: " + gender);
		

	}


}