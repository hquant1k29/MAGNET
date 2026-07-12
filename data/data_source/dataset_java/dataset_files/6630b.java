public class GPTCloneBench  {

 public void itemStateChanged (ItemEvent ie)  {
	
	if (show.isSelected())  {
		
	    cl.show(cards, "text");
			
	    card.requestFocus();
			
	
		} else  {
		
	    cl.show(cards, "notext");
			
	    card.requestFocusInWindow();
			
	
		}

	}


}