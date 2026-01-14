package code_coverage_4.code_coverage_4;

import static org.junit.Assert.*;

import org.junit.Test;

public class Func3Test {	
	@Test
	public void T1() {
	    assertThrows(ArithmeticException.class, () -> {
	        Function3.func3(10);
	    });
	}
}
