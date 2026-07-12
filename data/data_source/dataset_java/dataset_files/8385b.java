public class MainSix  {

    public static void main(String[] args)  {
	
        JFrame frame = new JFrame ("Music Player");
		
        JPanel iconPanel = new JPanel ();
		
        JPanel grid = new JPanel (new FlowLayout (FlowLayout.LEFT));
		
        JButton playButton = new JButton ("Play");
		
        JButton pauseButton = new JButton ("Pause");
		
        JButton stopButton = new JButton ("Stop");
		
        frame.getContentPane().add (iconPanel);
		
        iconPanel.add (playButton);
		
        iconPanel.add (pauseButton);
		
        iconPanel.add (stopButton);
		
        grid.setBackground (Color.PINK);
		
        frame.setLayout (new GridLayout (1, 1));
		
        frame.getContentPane().add (grid);
		
        frame.getContentPane().add (iconPanel);
		
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
        frame.pack ();
		
        frame.setLocationRelativeTo (null);
		
        frame.setVisible(true);
		
    
	}

}
