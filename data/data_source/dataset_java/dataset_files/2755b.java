public class GPTCloneBench  {

 public static void main (String [] args) {
	
    System.out.println("Hello World!");
		 
    String bunch = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		
    int mid = (bunch.length()+1)/2;
		 
    String[] splitStrings =  {
		bunch.substring(0,mid), bunch.substring(mid)
		}; 
    String firstMix = splitStrings[1]+splitStrings[0];
		 
    String[] arrs = firstMix.split("");
		 
    for (int i=1;
		i<3;
		i++) {
		
        String temp = arrs[i];
			 
        arrs[i]=arrs[arrs.length-i];
			 
        arrs[arrs.length-i]=temp;
			 
    
		}
    String makeOnes = Arrays.toString(arrs);
		 
    makeOnes=makeOnes.substring(1,makeOnes.length()-1).replaceAll(",","");
		 
    int x=2;
		 
    for (int i=(arrs.length/2-2);
		i<arrs.length/2;
		i++) {
		
        String temp = arrs[i];
			 
        arrs[i]=arrs[arrs.length/2+x];
			 
        arrs[arrs.length/2+x]=temp;
			 
        x--;
			 
    
		}
    String makeTwos = Arrays.toString(arrs);
		 
    makeTwos=makeTwos.substring(1,makeTwos.length()-1).replaceAll(",","");
		 
    System.out.println(firstMix);
		 
    System.out.println(makeOnes);
		 
    System.out.println(makeTwos);
		 

	}


}