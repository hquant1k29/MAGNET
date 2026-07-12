public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId,@RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Result<Product> result = productService.getProduct(request.getProductId());
		
    if (result.isSuccessful())  {
		
        return new ResponseEntity<>(result.getResult(), HttpStatus.OK);
			
    
		} else  {
		
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
    
		}

	}


}