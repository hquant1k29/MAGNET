public class GPTCloneBench  {

 public static void main (String [] args) {
	
    System.out.println ("Hello World!");
		
    String allChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
    int mid = (allChars.length () + 1) / 2;
		
    String[] splitStrings =  {
		allChars.substring (0, mid), allChars.substring (mid)
		};
    String firstMix = splitStrings[1] + splitStrings[0];
		 
    String[] arr = firstMix.split("");
		
    for (int i=1;
		 i<3;
		 i++)  {
		
        String temp=arr[i];
			 
        arr[i]=arr[arr.length-i];
			 
        arr[arr.length-i]=temp;
			 
    
		}
    String one = Arrays.toString(arr);
		
    one = one.substring(1,one.length()-1).replaceAll(",","");
		 
    int x=2;
		  
    for(int i=(arr.length/2 -2);
		 i<arr.length/2;
		 i++)  {
		
        String temp = arr[i];
			 
        arr[i]=arr[arr.length/2+x];
			
        arr[arr.length/2+x]=temp;
			
        x--;
			 
    
		} 
    String two = Arrays.toString(arr);
		
    two = two.substring(1,two.length()-1).replaceAll(",","");
		
    System.out.println(firstMix);
		 
    System.out.println(one);
		 
    System.out.println(two);
		 

	}


}