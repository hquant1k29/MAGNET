public class GPTCloneBench  {

@Override
public void onActivityResult(int requestCode, int resultCode, Intent data)  {
	
    super.onActivityResult(requestCode, resultCode, data);
		
    if (requestCode == ACTIVITY_REQUEST && resultCode == RESULT_OK)  {
		
        DBHelper helper = new DBHelper(this);
			
        SQLiteDatabase db = helper.getWritableDatabase();
			
        db.execSQL("INSERT INTO activity_log VALUES(current_timestamp)");
			
        db.close();
			
        helper.close();
			
    
		}

	}


}