package code_coverage_4.code_coverage_4;

public class WeakClass {
	public static int weakMethod(int x) {
	    int res = 0;
	    if (x > 0) {
	        res = 10;
	    }
	    return 100 / res; // תקלה: חלוקה ב-0 אם x <= 0
	}
}
