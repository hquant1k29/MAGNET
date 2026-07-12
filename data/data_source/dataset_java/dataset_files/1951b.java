public class GPTCloneBench  {

private void alter (XSSFWorkbook bookOld, HSSFWorkbook bookNew, Integer sign, XSSFCellStyle lookOld, HSSFCellStyle lookNew)  {
	
    lookNew.setAlignment (lookOld.getAlignment ());
		
    lookNew.setBorderBottom (lookOld.getBorderBottom ());
		
    lookNew.setBorderLeft (lookOld.getBorderLeft ());
		
    lookNew.setBorderRight (lookOld.getBorderRight ());
		
    lookNew.setBorderTop (lookOld.getBorderTop ());
		
    lookNew.setDataFormat (adapt (bookOld, bookNew, lookOld.getDataFormat ()));
		
    lookNew.setFillBackgroundColor (lookOld.getFillBackgroundColor ());
		
    lookNew.setFillForegroundColor (lookOld.getFillForegroundColor ());
		
    lookNew.setFillPattern (lookOld.getFillPattern ());
		
    lookNew.setFont (adapt (bookNew, (XSSFFont) lookOld.getFont ()));
		
    lookNew.setHidden (lookOld.getHidden ());
		
    lookNew.setIndention (lookOld.getIndention ());
		
    lookNew.setLocked (lookOld.getLocked ());
		
    lookNew.setVerticalAlignment (lookOld.getVerticalAlignment ());
		
    lookNew.setWrapText (lookOld.getWrapText ());
		
    this.appearanceMap.put (sign, lookNew);
		

	}


}