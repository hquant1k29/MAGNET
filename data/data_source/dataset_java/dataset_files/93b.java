public class GPTCloneBench  {

 public static void main (String [] args) {
	
    System.out.println("Hello World!");
		 
    String letters="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		 
    int mid = (letters.length()+1)/2;
		 
    String[] sliceString =  {
		letters.substring(0,mid), letters.substring(mid)
		}; 
    String firstMix = sliceString[1]+sliceString[0];
		 
    String[] arr = firstMix.split("");
		 
    for (int i=1;
		i<3;
		i++) {
		
        String temp=arr[i];
			 
        arr[i]=arr[arr.length-i];
			 
        arr[arr.length-i]=temp;
			
    
		}
    String makeOne = Arrays.toString(arr);
		 
    makeOne=makeOne.substring(1,makeOne.length()-1).replaceAll(",","");
		 
    int x=2;
		 
    for (int i=(arr.length/2-2);
		i<arr.length/2;
		i++) {
		
        String temp = arr[i];
			 
        arr[i]=arr[arr.length/2+x];
			 
        arr[arr.length/2+x]=temp;
			 
        x--;
			 
    
		}
    String makeTwo = Arrays.toString(arr);
		 
    makeTwo=makeTwo.substring(1,makeTwo.length()-1).replaceAll(",","");
		 
    System.out.println(firstMix);
		 
    System.out.println(makeOne);
		 
    System.out.println(makeTwo);
		

	}


}