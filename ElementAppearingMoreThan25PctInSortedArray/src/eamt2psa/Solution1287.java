package eamt2psa;
import java.util.HashMap; 
public class Solution1287 {
	public static void main(String[]args) {
		int [] arr = {1,2,2,6,6,6,6,7,10};
		findSpecialInteger(arr);
	}
	
	public static int findSpecialInteger(int [] arr) {
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>(); // the key(first parameter) is the number from the array. 
		// The value(second parameter) is the count of occurrences of a certain number in the array.
		for(int num: arr) {
			map.put(num, map.getOrDefault(num, 0) + 1); // This line updates the count of the number in the map.
			if(map.get(num) > arr.length/4) { // if the number occurs more than 25%, 
				return num; // return the number.
			}
		}
		return -1; 
	}
}
