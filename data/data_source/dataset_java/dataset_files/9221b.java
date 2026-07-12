public class GPTCloneBench  {

     public void actionPerformed (ActionEvent e)  {
	
            JPanel newPanel = new JPanel ();
		
            newPanel.setBackground (Color.BLUE);
		
            frame.add (newPanel);
		
            long start = System.currentTimeMillis ();
		
            frame.remove (panel);
		
            long end = System.currentTimeMillis ();
		
            frame.validate ();
		

	}


}