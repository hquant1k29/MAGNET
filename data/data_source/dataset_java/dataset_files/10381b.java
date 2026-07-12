public class GPTCloneBench  {

private static void decimalToHex(int decimal)  {
	
    DecimalFormat decFormat = new DecimalFormat("###.##");
		
    String hex = decFormat.format(decimal);
		
    System.out.println(hex);
		

	}


}