package code_coverage_4.code_coverage_4;

import static org.junit.Assert.*;

import org.junit.Test;

public class Func2Test {
	@Test
	public void T1() {
		String result = Function2.func2(4, 28);
		assertEquals("p=14.00, q=2.00", result);
	}

	@Test
	public void T2() {
		String result = Function2.func2(0, 6);
		// לפי מה שחיה אמרה
		assertEquals("p=0.00, q=Infinity", result);
	}
}
