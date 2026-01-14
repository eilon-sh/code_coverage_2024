package code_coverage_4.code_coverage_4;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

public class weakClassTest {
	@Test
	public void Statement_T1() {
		int result = WeakClass.weakMethod(5);
		assertEquals(10, result);
	}
		
	@Test
	public void Branch_T1() {
		int result = WeakClass.weakMethod(5);
		assertEquals(10, result);

	}
	
	@Test
	public void Branch_T2() {
		assertThrows(ArithmeticException.class, () -> {
			WeakClass.weakMethod(-1);
	    });
	}

}
