public class GPTCloneBench  {

 public void itemStateChanged (ItemEvent ie)  {
	
	if (show.isSelected())  {
		
	    cl.show(cards, "text");
			
	    card.setVisible(true);
			
	
		} else  {
		
	    cl.show(cards, "notext");
			
	    card.setVisible(false);
			
	
		} 

	}


}