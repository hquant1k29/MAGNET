public class GPTCloneBench  {

private String acquireContactName(Context context, String phoneNumber)  {
	
    String name = "";
		
    Uri uri = Uri.withAppendedPath(ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(phoneNumber));
		
    ContentResolver contentResolver = context.getContentResolver();
		
    Cursor result = contentResolver.query(uri, new String[]  {
		ContactsContract.PhoneLookup.DISPLAY_NAME
		}, null, null, null);
		
    if(result == null) return name;
		
    if(result.moveToFirst()) name = result.getString(0);
		
    result.close();
		
    return name;
		

	}


}