package p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class App02 {
	public static int removeElement(int[] nums, int val) {

		List<Integer> list = new ArrayList<Integer>();

		for (int i = 0; i < nums.length; i++) {
			list.add(nums[i]);
		}

		System.out.println(list);

		for (int i = 0; i < nums.length; i++) {
			if (list.get(i) == val)
				list.set(i, 0);
		}

		for (int i = 0; i < nums.length; i++) {
			nums[i] = list.get(i);
		}

		
		
		for(int i=0;i<nums.length;i++) {
			for(int j=i+1;j<nums.length;j++) {
				if(nums[i]<nums[j]) {
					int temp=nums[j];
					nums[j]=nums[i];
					nums[i]=temp;
					
				}
			}
		}
		
		int cnt = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > 0)
				cnt++;
		}

		System.out.println(cnt);

		for (int i = 0; i < nums.length; i++) {

			System.out.print(nums[i]);
		}

		return cnt;

	}

	public static void main(String[] args) {

		int arr[] = { 3, 2, 2, 3 };
		int val = 3;
		removeElement(arr, val);
	}

}
