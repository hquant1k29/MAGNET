public class GPTCloneBench  {

 public void itemStateChanged (ItemEvent ie)  {
	
	if (show.isSelected())  {
		
	    cl.show(cards, "text");
			
	    card.setForeground(Color.RED);
			
	
		} else  {
		
	    cl.show(cards, "notext");
			
	    card.setForeground(Color.BLUE);
			
	
		} 

	}


}