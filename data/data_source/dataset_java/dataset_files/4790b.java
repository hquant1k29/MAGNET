public class GPTCloneBench  {

 public static void main (String [] args) {
	
    System.out.println("Hello World!");
		 
    String alpha="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		 
    int mid = (alpha.length()+1)/2;
		 
    String[] spString =  {
		alpha.substring(0,mid), alpha.substring(mid)
		}; 
    String firstMix = spString[1]+spString[0];
		 
    String[] arr = firstMix.split("");
		 
    for (int i=1;
		i<3;
		i++) {
		
        String temp=arr[i];
			 
        arr[i]=arr[arr.length-i];
			 
        arr[arr.length-i]=temp;
			 
    
		}
    String one = Arrays.toString(arr);
		 
    one=one.substring(1,one.length()-1).replaceAll(",","");
		 
    int j=2;
		 
    for (int i=(arr.length/2-2);
		i<arr.length/2;
		i++) {
		
        String temp=arr[i];
			 
        arr[i]=arr[arr.length/2+j];
			 
        arr[arr.length/2+j]=temp;
			 
        j--;
			 
    
		} 
    String two = Arrays.toString(arr);
		 
    two=two.substring(1,two.length()-1).replaceAll(",","");
		 
    System.out.println(firstMix);
		 
    System.out.println(one);
		 
    System.out.println(two);
		 

	}


}