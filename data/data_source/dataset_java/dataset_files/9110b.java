public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    long start = System.nanoTime ();
		
    frame.getContentPane().remove(panel);
		
    long end = System.nanoTime ();
		
    JPanel newPanel = new JPanel ();
		
    newPanel.setBackground (Color.YELLOW);
		
    frame.getContentPane().add(newPanel);
		
    frame.pack();
		

	}


}