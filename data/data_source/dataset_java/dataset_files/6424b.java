public class GPTCloneBench  {

 private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	styleNew.setAlignment (styleOld.getAlignment ());
		
styleNew.setBorder (styleOld.getBorder ());
		
styleNew.setDataFormat (this.transform (workbookOld, workbookNew, styleOld.getDataFormat ()));
		
styleNew.setFill (styleOld.getFill ());
		
styleNew.setFont (this.transform (workbookNew, styleOld.getFont (workbookOld)));
		
styleNew.setHidden (styleOld.getHidden ());
		
styleNew.setIndention (styleOld.getIndention ());
		
styleNew.setLocked (styleOld.getLocked ());
		
styleNew.setVerticalAlignment (styleOld.getVerticalAlignment ());
		
styleNew.setWrapText (styleOld.getWrapText ());
		
this.styleMap.put (hash, styleNew);
		

	}


}