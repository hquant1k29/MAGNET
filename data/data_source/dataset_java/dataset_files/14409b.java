public class GPTCloneBench  {

private String extractContactName(Context context, String phone_no)  {
	
    String name = "";
		
    ContentResolver cr = context.getContentResolver();
		
    Uri uri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(phone_no));
		
    Cursor cursor = cr.query(uri, new String[] {
		ContactsContract.PhoneLookup.DISPLAY_NAME
		}, null, null, null);
		
    if(cursor == null) return name;
		
    if(cursor.moveToFirst()) name = cursor.getString(cursor.getColumnIndex(ContactsContract.PhoneLookup.DISPLAY_NAME));
		
    cursor.close();
		
    return name;
		

	}


}