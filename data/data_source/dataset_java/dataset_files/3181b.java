public class GPTCloneBench  {

 public static String convertToEnglish(String phrase)  {
	
    if (phrase == null)  {
		
        return null;
			
    
		}
    String transpose = phrase.replace ('4', 'a').replace ('1', 'l').replace ('2', 'z').replace ('5', 's').replace ('8', 'b').replace('0', 'o').replace('7', 't').replace("|_|", "u").replace("3", "e");
		
    transpose = transpose.replace(" e ", " 3 ");
		
    if (transpose.startsWith("e "))  {
		
        transpose = "3 " + transpose.substring(2);
			
    
		}
    if (transpose.endsWith(" e"))  {
		
        transpose = transpose.substring(0, transpose.length() - 2) + " 3";
			
    
		}
    return transpose;
		

	}


}