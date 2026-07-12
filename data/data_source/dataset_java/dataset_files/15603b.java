public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    styleTransform(cellOld, cellNew);
		
    cellTypeTransform(cellOld, cellNew);
		

	}


}