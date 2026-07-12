public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        DatabaseManager dbManager =  new DatabaseManager(this);
			
        dbManager.insertData(data.getData().toString());
			
        dbManager.close ();
			
    
		}

	}


}