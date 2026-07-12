public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    long start = System.nanoTime();
		
    frame.getContentPane().removeAll();
		
    long end = System.nanoTime();
		
    JPanel newPanel = new JPanel ();
		
    newPanel.setBackground (Color.DARK_GRAY);
		
    frame.add (newPanel, BorderLayout.EAST);
		
    frame.revalidate();
		

	}


}