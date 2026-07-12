public class GPTCloneBench  {

 public void itemStateChanged (ItemEvent ie)  {
	
	if (show.isSelected())  {
		
	    cl.show(cards, "text");
			
	    card.setEnabled(true);
			
	
		} else  {
		
	    cl.show(cards, "notext");
			
	    card.setEnabled(false);
			
	
		} 

	}


}