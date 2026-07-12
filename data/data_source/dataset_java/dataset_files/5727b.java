public class GPTCloneBench  {

protected void onActivityResult (int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult (requestCode, resultCode, data);
		
    if (requestCode == IMAGE_CAPTURE && resultCode == Activity.RESULT_OK)  {
		
        DBHelper dbHelper = new DBHelper (this);
			
        SQLiteDatabase sql = dbHelper.getWritableDatabase ();
			
        ContentValues values = new ContentValues();
			
        values.put("path", "path");
			
        sql.insert("table_name", null, values);
			 
        sql.close ();
			
        dbHelper.close ();
			
    
		}

	}


}