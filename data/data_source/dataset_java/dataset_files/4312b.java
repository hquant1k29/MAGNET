public class GPTCloneBench  {

 public static void main(String [] args)  {
	
   Scanner data = new Scanner (System.in);
		
   final int minLength = 6;
		
   Scanner one = new Scanner (System.in);
		
   System.out.println("Input your Username: ");
		
   String s = one.nextLine();
		
   if (s.length() < minLength)  {
		
      System.out.println("Username must be at least " + minLength + " characters long");
			
      System.out.println("Input Username again: ");
			
      s = one.nextLine();
			
   
		}
   System.out.println("Username accepted: " + s);
		
   Scanner two = new Scanner (System.in);
		
   System.out.println("Input your age: ");
		
   int a = two.nextInt();
		
   System.out.println("Age accepted: " + a);
		
   Scanner three = new Scanner (System.in);
		
   System.out.println("Input your gender: ");
		
   String sex = three.nextLine();
		
   System.out.println("Gender accepted: " + sex);
		

	}


}