public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        DataBaseCreator dbCreator = new DataBaseCreator(this);
			
        dbCreator.insertData(data.getData().toString());
			
        dbCreator.close ();
			
    
		}

	}


}