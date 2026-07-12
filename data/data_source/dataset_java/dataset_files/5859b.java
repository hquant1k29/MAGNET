public class GPTCloneBench  {

public static void main (String...args)  {
	
    processor = new DefaultProcessor ();
		
    int [] values = new int []  {
		0, 4, 10, 12, 100, 108, 299, 1000, 1003, 2040, 45213, 100000, 100005, 100010, 202020, 202022, 999999, 1000000, 1000001, 10000000, 10000007, 99999999, Integer.MAX_VALUE, Integer.MIN_VALUE
		};
    double [] strValues = new double []  {
		"0", "1.30", "0001.00", "3.141592"
		};
    for (int val : values)  {
		
        System.out.println (val + " = " + processor.getName (val));
			
    
		}
    for (double strVal : strValues)  {
		
        System.out.println (strVal + " = " + processor.getName (strVal));
			
    
		}
    StringBuilder bigNumber = new StringBuilder ();
		
    for (int d = 0;
		
    d < 66;
		 d ++)  {
		
        bigNumber.append (Math.floor(Math.random () * 10));
			
    
		}
    bigNumber.append (".");
		
    for (int d = 0;
		
    d < 26;
		 d ++)  {
		
        bigNumber.append (Math.floor(Math.random () * 10));
			
    
		}
    System.out.println (bigNumber.toString () + " = " + processor.getName (bigNumber.toString ()));
		

	}


}