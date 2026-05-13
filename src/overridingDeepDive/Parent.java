package overridingDeepDive;

import java.io.FileNotFoundException;
import java.io.IOException;
//import java.sql.SQLException;

public class Parent {
	public void method() throws IOException {

	}

}

class Child1 extends Parent { // no exception will work -- narrower - no checked exception)

	public void method() {

	}
}

class Child2 extends Parent { // correct because FileNotFoundException is child of Ioexception

	public void method() throws FileNotFoundException {

	}
}

//class Child3 extends Parent { // incorrect that is why giving error -- it is supertype of IOException
//
//	public void method() throws Exception {
//
//	}
//}
//
//class Child4 extends Parent { //  incorrect new checked exception not in parent. 
//
//	public void method() throws SQLException { 
//
//	}
//}


class Child5 extends Parent { // correct -- unchecked exceptions can always be given. 

	public void method() throws ArrayIndexOutOfBoundsException {

	}
}

