public class GPTCloneBench  {

 public static void main(String[] args)  {
	
        HashMap<Integer, Character> hm = new HashMap<>();
		
        System.out.println("Enter a String:");
		
        Scanner sc = new Scanner(System.in);
		
        String s1 = sc.nextLine();
		
 
        for (int i = 0;
		 i < s1.length();
		 i++)  {
		
            if (!hm.containsKey(s1.charAt(i)))  {
			
                hm.put(i, s1.charAt(i));
				
            
			}
        
		}
        System.out.println("The Characters are:" + hm);
		

	}


}