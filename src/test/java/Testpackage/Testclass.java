package Testpackage;

import org.testng.annotations.Test;

import Basepackage.BaseClass;
import Pagepackage.PageClass;

public class Testclass extends BaseClass {
	
	@Test
	public void Purplle_Test() throws Exception {
		PageClass pc = new PageClass(driver);
		pc.verify_title();
		pc.print_number_links();
		pc.Search_option("Shampoo");
		pc.click_categories();
		pc.product_checkout();
		pc.display_cart();
		pc.order_price_details();
		pc.display_menus();
		pc.shopcategories();
		pc.lipcare_option();

	}
}
