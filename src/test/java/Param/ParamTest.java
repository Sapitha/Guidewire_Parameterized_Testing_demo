package Param;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ParamTest {

	@ParameterizedTest
	@CsvSource({
        "3,1,2",
        "12,5,7",
        "10,4,6"
    })
	//@Test
	void testAdd(int ex, int a, int b) {
	Param c=new Param();
	assertEquals(ex,c.add(a,b));
	}

	//@Test
	@ParameterizedTest
	@CsvSource({
		"2,2",
		"10,10",
		"4,4"
	})
	void testEven(int num) {
	Param c=new Param();
	assertTrue(c.even(num));
	}

	
	//@Test
	@ParameterizedTest
	@CsvSource({
		"2,1,2",
		"35,5,7",
		"24,4,6"
	})
	void testMul(int ex, int a, int b) {
	Param c=new Param();
	assertEquals(ex,c.mul(a,b));
	}

}
