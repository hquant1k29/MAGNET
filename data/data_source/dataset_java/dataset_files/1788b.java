public class GPTCloneBench  {

 private void transForm() {
	
    String call = "transform ";
		
    System.out.println (call + "Workbook.");
		
    XSSFSheet sheetNew;
		
    HSSFSheet sheetOld;
		
    this.workbookNew.copyAllSheetsFrom(this.workbookOld);
		
    this.workbookNew.setForceFormulaRecalculation(this.workbookOld.getForceFormulaRecalculation());
		
    this.workbookNew.setMissingCellPolicy(this.workbookOld.getMissingCellPolicy());
		
    for (int i = 0;
		 i < this.workbookOld.getNumberOfSheets();
		 i ++)  {
		
        sheetOld = this.workbookOld.getSheetAt(i);
			
        sheetNew = this.workbookNew.getSheet(sheetOld.getSheetName());
			
        System.out.println(call + "Sheet erstellen: " + sheetOld.getSheetName());
			
        sheetNew = this.workbookNew.duplicateSheet(sheetOld.getSheetName());
			
        this.transform(sheetOld, sheetNew);
			
    
		}
    System.out.println(call + "Anzahl verwendeter Styles: "+this.styleMap.size());
		
    System.out.println(call + "abgeschlossen");
		

	}


}