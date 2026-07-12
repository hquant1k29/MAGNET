public class GPTCloneBench  {

 public static void main(String[] args)  {
	
	    Scanner scan = new Scanner (System.in);
		
	    int numOfItems = 20;
		
	    String[] arrayOfNames = new String[numOfItems];
		
	    String temp;
		
	    int maxItems;
		
	    while (maxItems < arrayOfNames.length)  {
		
	      System.out.print("Enter Item " + (maxItems + 1) + " : ");
			
	      temp = scan.nextLine();
			
	      if (arrOfNames[0].equals(temp))  {
			
		maxItems = maxItems;
				
		break;
				
	      
			} else  {
			
		arrayOfNames[maxItems] = temp;
				
		maxItems++;
				
	      
			}
	    
		}
	    for (int i = 0;
		 i < maxItems;
		 i++)  {
		
	      System.out.print("Item # " + (i + 1) + " : ");
			
	      System.out.println(arrayOfNames[i] + "\n");
			
	    
		}

	}


}