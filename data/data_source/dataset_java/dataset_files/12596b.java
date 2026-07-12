public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int code=0;
		
    int [] rgb = new int[3];
		
    int [] mask = new int[] {
		0xFF0000, 0xFF00, 0xFF
		};
    for(int i=0;
		 i<3;
		 i++) {
		
        System.out.println ("Please enter "+(i==0?"red":i==1?"green":"blue")+' '+"color. Range [0, 255] only please.");
			
        rgb[i]=new Scanner(System.in).nextInt();
			
        code += (int) rgb[i] << (i==0?16:i==1?8:0);
			
    
		}
    System.out.println ("The code is " + code + ".");
		
    for(int i=0;
		 i<3;
		 i++)
        System.out.println ((i==0?'R':i==1?'G':'B')+": "+((code & mask[i])>>(i==0?16:i==1?8:0)));
		

	}


}