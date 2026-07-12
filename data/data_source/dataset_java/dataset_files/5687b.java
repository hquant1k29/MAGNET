public class GPTCloneBench  {

protected void onCreate (Bundle savedInstanceState)  {
	
    super.onCreate (savedInstanceState);
		
    setContentView (R.layout.activity_main);
		
    Window window = this.getWindow ();
		
    window.addFlags (WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED);
		
    window.addFlags (WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
		
    txtMessage = (TextView) findViewById (R.id.txtMesssage);
		
    Button buttonTwo = (Button) findViewById (R.id.block2);
		
    Button buttonFour = (Button) findViewById (R.id.block4);
		
    Button buttonSix = (Button) findViewById (R.id.block6);
		
    buttonTwo.setOnClickListener (this);
		
    buttonFour.setOnClickListener (this);
		
    buttonSix.setOnClickListener (this);
		

	}


}