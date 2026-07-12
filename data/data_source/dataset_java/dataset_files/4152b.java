public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    long start = System.currentTimeMillis ();
		
    frame.remove (panel);
		
    long end = System.currentTimeMillis ();
		
    JPanel newPanel = new JPanel ();
		
    newPanel.setBackground (Color.RED);
		
    frame.add (newPanel);
		
    frame.validate ();
		

	}


}