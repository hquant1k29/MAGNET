public class GPTCloneBench  {

  public static void main (String...args)  {
	
    processor = new DefaultProcessor ();
		
    List<Long> values = Arrays.asList(0L, 4L, 10L, 12L, 100L, 108L, 299L, 1000L, 1003L, 2040L, 45213L, 100000L, 100005L, 100010L, 202020L, 202022L, 999999L, 1000000L, 1000001L, 10000000L, 10000007L, 99999999L, Long.MAX_VALUE, Long.MIN_VALUE);
		
    String [] strValues = new String []  {
		"0", "1.30", "0001.00", "3.141592"
		};
    for (Long val : values)  {
		
        System.out.println (val + " = " + processor.getName (val));
			
    
		}
    for (String strVal : strValues)  {
		
        System.out.println (strVal + " = " + processor.getName (strVal));
			
    
		}
    StringBuilder bigNumber = new StringBuilder ();
		
    for (int d = 0;
		
    d < 66;
		 d ++)  {
		
        bigNumber.append ((char) ((Math.random () * 10) + '0'));
			
    
		}
    bigNumber.append (".");
		
    for (int d = 0;
		
    d < 26;
		 d ++)  {
		
        bigNumber.append ((char) ((Math.random () * 10) + '0'));
			
    
		}
    System.out.println (bigNumber.toString () + " = " + processor.getName (bigNumber.toString ()));
		

	}


}