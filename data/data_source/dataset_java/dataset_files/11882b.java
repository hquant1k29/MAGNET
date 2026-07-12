public class GPTCloneBench  {

 public void processRow(ResultSet rs) throws SQLException  {
	
    Long id = rs.getLong("CUSTOMER_ID");
		
    Order order = new Order();
		
    order.setId(rs.getLong("ORDER_ID"));
		
    map.computeIfPresent(id, (customerId, customerObject) ->  {
		
            List<Order> orders = Optional.ofNullable(customerObject.getOrders())
                    .orElseGet(ArrayList::new);
			
            orders.add(order);
			
            customerObject.setOrders(orders);
			
            return customerObject;
			
    
		});
		

	}


}