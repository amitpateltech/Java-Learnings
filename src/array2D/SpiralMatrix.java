package array2D;

import java.util.ArrayList;

public class SpiralMatrix {
	public static void main(String []main) {
		int[][] arr = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
		
	}
	 public ArrayList<Integer> spirallyTraverse(int[][] arr) {
	        ArrayList<Integer> ans = new ArrayList<>();
	        int n=arr.length;
	        int m=arr[0].length;
	        int firstRow =0;
	        int lastrow=m-1;
	        int lastColumn=n-1;
	        int firstColumn=0;
	      
	        while(firstRow<=lastrow && firstColumn<=lastColumn) {
	        	//right
	        	for(int i=firstColumn;i<lastColumn;i++) {
	        		ans.add(arr[firstRow][i]);
	        	}
	        	firstRow++;
	        	if(firstRow>lastrow || firstColumn>lastColumn) break;
	        	//down
	        	for(int i=firstRow;i<lastrow;i++) {
	        		ans.add(arr[i][lastColumn]);
	        	}
	        	lastColumn--;
	        	//left
	        	for(int i=lastColumn;i>=firstColumn;i--) {
	        		ans.add(arr[lastrow][i]);
	        		
	        	}
	        	lastrow--;
	        	//up
	        	for(int i=lastrow;i>=firstRow;i--) {
	        		ans.add(arr[i][firstColumn]);
	        	}
	        	firstColumn++;
	        	
	        }
	        return ans;
	    }
}
