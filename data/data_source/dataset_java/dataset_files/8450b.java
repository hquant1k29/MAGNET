public class GPTCloneBench  {

 protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	 
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        BigDataBaseHelper dataBaseHelper = new BigDataBaseHelper(this);
			
        dataBaseHelper.insertData(data.getData().toString());
			
        dataBaseHelper.close ();
			
    
		}

	}


}