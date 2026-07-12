public class GPTCloneBench  {

 public void run ()  {
	JMenuBar menuBar = new JMenuBar();
		
    JMenu mainMenu = new JMenu("A regular menu");
		
    mainMenu.add(new JMenuItem("Menu item"));
		
    JMenu gridMenu = new JMenu("Grid Menu");
		
    gridMenu.getPopupMenu().setLayout(new BoxLayout(gridMenu, BoxLayout.X_AXIS));
		
    gridMenu.add(new JMenuItem("Top Left"));
		
    gridMenu.add(new JMenuItem("Top Right"));
		
    gridMenu.add(new JMenuItem("Bottom Left"));
		
    gridMenu.add(new JMenuItem("Bottom Right"));
		
    mainMenu.add(gridMenu);
		
    menuBar.add(mainMenu);
		
    JFrame frame = new JFrame("Menus");
		
    frame.setJMenuBar(menuBar);
		
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
    frame.pack();
		
    frame.setVisible(true);
		

	}


}