public class GPTCloneBench  {

 public static void countString(String str, char searchKey) {
	
    int count = 0;
		
    String[] arr = str.split("");
		
    for(int i = 0;
		 i < arr.length;
		 i++)
        if(arr[i].equals(Character.toString(searchKey))) count++;
		
    System.out.println("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	} 


}