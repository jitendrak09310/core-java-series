package collectionsFramework;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

	public static void main(String[] args) {

		HashMap<Integer, String> map = new HashMap<>();
		map.put(1, "Jitendra");
		map.put(2, "Jitendra");
		map.put(1, "Rahul");
		map.put(3, null);
		map.put(null, "mj");
		map.put(null, "loki");

//		System.out.println(map);

//		map iteration

		for (Map.Entry<Integer, String> mp : map.entrySet()) {
			System.out.println(mp.getKey() + " : " + mp.getValue());

		}

	}

}
