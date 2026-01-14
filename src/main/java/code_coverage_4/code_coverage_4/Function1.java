package code_coverage_4.code_coverage_4;

public class Function1 {
	
	public static int func1(int x, int y, int z) {
	    int res = 0; // s1

	    if ((x != 0) & ((y == 0))) { // s2
	        res = z / 10; // s3
	    }
		res = res/x; // 4

	    return res; // s5
	}
}
