package MSS.M3000.M3300;

//import static org.junit.Assert.*;

import org.junit.Test;

public class M3343MBDWRBeanTest {

	@Test
	public void testCheckCarSevice() {
		String result=new M3343MBDWRBean().checkCarSevice("RHC03S2062","UK");
		System.out.println(result);
	}

}
