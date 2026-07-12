public class GPTCloneBench  {

 public static void main(String[] args)  {
	
        HashMap<Character, Integer> hm = new HashMap<>();
		
        System.out.println("Enter an String:");
		
        Scanner sc = new Scanner(System.in);
		
        String s1 = sc.nextLine();
		
 
        for (int i = 0;
		 i < s1.length();
		 i++)  {
		
            if (!hm.containsKey(s1.charAt(i)))  {
			
                hm.put(s1.charAt(i), 1);
				
            
			}
            else {
			
                Integer count = hm.get(s1.charAt(i)) + 1;
				
                hm.put(s1.charAt(i), count);
				
            
			}
        
		}
        System.out.println("The Characters are:" + hm);
		

	}


}