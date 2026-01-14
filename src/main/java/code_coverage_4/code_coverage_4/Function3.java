package code_coverage_4.code_coverage_4;

public class Function3 {
	public static String func3(int x) {
	    int result = 10; // s1
	    if (x > 0) { // s2
	        result = result / x; // s3
	    }
	    result = result / 0; // s4
	    return String.format("result=%d", result); // s5
	}
}
