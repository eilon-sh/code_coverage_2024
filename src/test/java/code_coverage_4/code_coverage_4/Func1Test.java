package code_coverage_4.code_coverage_4;

import static org.junit.Assert.*;
import org.junit.Test;

public class Func1Test {
	@Test
	public void T1() {
		int result = Function1.func1(10, 0, 100);
		assertEquals(1, result);
	}
	
	@Test
	public void T2() {
		assertThrows(ArithmeticException.class, () -> {
			Function1.func1(0, 5, 100);
	    });
	}
}
