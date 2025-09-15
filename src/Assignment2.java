public class Assignment2 {
	
	public static void main(String[] args) {
		//int[] permutation = {0,1,3,2};
		//int[] directions= {-1,1,-1,1};
		int[][] result = generatePermutations(3);
		for(int i=0;i<=(result[0].length-1);i++) {
			System.out.println(result[5][i]);
		}
//		System.out.println(findMobileIndexes(permutation,directions));
	//	}
	}
	
	// Task 1
	public static boolean isSquareMatrix(boolean[][] matrix) {
		// ---------------write your code BELOW this line only! ------------------
		//throw new UnsupportedOperationException();
		if(matrix==null) {
			return false;
		}
		else if(matrix.length==0) {
			return false;
		}
		else {
		int n=matrix.length;
		boolean ans=true;
		for(int i=0;i<=(n-1)&&ans;i++) {
			if(matrix[i].length!=n) {
				ans=false;
			}
		}
		return ans;
		}
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 2
	public static boolean isSymmetricMatrix(boolean[][] matrix) {
		// ---------------write your code BELOW this line only! ------------------
		boolean ans=isSquareMatrix(matrix);
		int n=matrix.length;
		for(int i=0; i<=(n-1)&&ans;i++) {
			for(int j=0;j<=(n-1)&&ans;j++) {
				if(matrix[i][j]!=matrix[j][i]) {
					ans=false;
				}
			}
		}
		return ans;
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 3
	public static boolean isAntiReflexiveMatrix(boolean[][] matrix) {
		// ---------------write your code BELOW this line only! ------------------
		//throw new UnsupportedOperationException();
		int n=matrix.length;
		boolean ans=true;
		for(int i=0; i<=(n-1)&&ans;i++) {
			if(matrix[i][i]) {
				ans=false;
			}
		}
		return ans;
		
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 4
	public static boolean isLegalInstance(boolean[][] matrix) {
		// ---------------write your code BELOW this line only! ------------------
		
		return isSquareMatrix(matrix)&&isSymmetricMatrix(matrix)&&isAntiReflexiveMatrix(matrix);
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 5
	public static boolean isPermutation(int[] array) {
		// ---------------write your code BELOW this line only! ------------------
		//throw new UnsupportedOperationException();
		
		boolean ans=true;
		for(int n=0;n<=(array.length-1)&&ans;n++) {
			for(int i=0; i<=(array.length-1)&&ans;i++) {
				if(array[i]==n) {
					i=array.length-1;
				}
				else if(i==array.length-1) {
					ans=false;
				}
			}
			
		}
		return ans;
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 6
	public static boolean hasLegalSteps(boolean[][] flights, int[] tour) {
		// ---------------write your code BELOW this line only! ------------------
		boolean ans=true;
		int n=tour.length;
		for(int i=0;i<(n-1)&&ans;i++) {
			if(!flights[tour[i]][tour[i+1]]) {
				ans=false;
			}
		}
		if(ans){
			ans=flights[tour[n-1]][tour[0]];
		}
		
		return ans;
		//throw new UnsupportedOperationException();
		
		
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 7
	public static boolean isSolution(boolean[][] flights, int[] tour) {
		// ---------------write your code BELOW this line only! ------------------
		if(tour.length!=flights.length) {
			throw new UnsupportedOperationException();
		}
		return ((tour[0]==0) && (isPermutation(tour)) && (hasLegalSteps(flights,tour)));
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	////////////////////////////////////////
	/////// Part 1 ends here ////////
	////////////////////////////////////////
	
	// Task 8
	public static int[] createFirstPerm(int n) {
		// ---------------write your code BELOW this line only! ------------------
		int[] perm = new int[n];
		for(int i=0;i<=(n-1);i++) {
			perm[i]=i;
		}
		return perm;
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 9
	public static int factorial(int n) {
		// ---------------write your code BELOW this line only! ------------------
		int ans=1;
		for(int i=1;i<=n;i++) {
			ans=ans*i;
		}
		return ans;
		
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 10
	public static void copyArray(int[] source, int[] destination) {
		// ---------------write your code BELOW this line only! ------------------
		for(int i=0;i<=(source.length-1);i++) {
			destination[i]=source[i];
		}
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 11
	public static void swap(int[] permutation, int[] directions, int mobileIndex) {
		// ---------------write your code BELOW this line only! ------------------
	    //throw new UnsupportedOperationException();
		if(mobileIndex+directions[mobileIndex]>(permutation.length-1)) {
			return;
		}
			int i=mobileIndex+directions[mobileIndex];
			
			int temp = permutation[mobileIndex];
			permutation[mobileIndex]=permutation[i];
			permutation[i]=temp;
			
			temp=directions[i];
			directions[i]=directions[mobileIndex];
			directions[mobileIndex]=temp;
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 12
	public static void reverseDirections(int[] permutation, int[] directions, int mobileElement) {
		// ---------------write your code BELOW this line only! ------------------
		if(permutation.length==0) {
			return;
		}
		for(int i=0;i<=(permutation.length-1);i++) {
			if(permutation[i]>mobileElement) {
				directions[i]=directions[i]*(-1);
			}
		}
		
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 13
	public static int findMobileIndex(int[] permutation, int[] directions) {
		// ---------------write your code BELOW this line only! ------------------
		boolean mobile[]=findMobileIndexes(permutation,directions);
		int mobileIndex=-1;
		for(int i=0;i<=(mobile.length-1);i++) {
			if(mobile[i] && (mobileIndex==-1 || permutation[i]>permutation[mobileIndex])){
				mobileIndex=i;
			}
		}
		return mobileIndex;
		
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	//Task 13_b
	//this is a helper function for findMobileIndex function
	public static boolean[] findMobileIndexes(int[] permutation, int[] directions) {
		int n=permutation.length;
		boolean[] mobile = new boolean[n];
		for(int i=0;i<=(n-1);i++) {
			mobile[i]=false;
		}
		for(int i=0;i<=(n-1);i++) {
			if(directions[i]==1 && ((i+1)<=(n-1)) && permutation[i]>permutation[i+1]){
					mobile[i]=true;;
				}
			if(directions[i]==-1 && (i-1)>=0 && (permutation[i]>permutation[i-1])) {
				mobile[i]=true;
			}
		}
		return mobile;
	}
	// Task 14
	public static int[][] generatePermutations(int n) {
		// ---------------write your code BELOW this line only! ------------------
		int[] permutation=new int[n];
		for(int i=0;i<=(n-1);i++) {
			permutation[i]=i;
		}
		int[] directions=new int[n];
		for(int i=0;i<=(n-1);i++) {
			directions[i]=-1;
		}
		int[][] result = new int[factorial(n)][n];
		copyArray(permutation,result[0]);
		for(int i=1;i<factorial(n);i++) {
			int mobileIndex= findMobileIndex(permutation,directions);
			swap(permutation,directions,mobileIndex);
			copyArray(permutation,result[i]);
			reverseDirections(permutation,directions,mobileIndex);
		}		
		return result;	
		//throw new UnsupportedOperationException();
		// ---------------write your code ABOVE this line only! ------------------
	}
	
	// Task 15
	public static int[] solve(boolean[][] flights) {
		// ---------------write your code BELOW this line only! ------------------
		if(!isLegalInstance(flights)) {
			throw new UnsupportedOperationException();
		}
		int[][] permutations=generatePermutations(flights[0].length);
		int[] ans=null;
		int[] tour;
		for(int i=0;i<=permutations.length-1&&ans==null;i++) {
			tour=permutations[i];
			if(isSolution(flights,tour)) {
				ans=tour;
			}
		}
		return ans;
		// ---------------write your code ABOVE this line only! ------------------
	}
	// Task 16
/*	public static boolean solve2(boolean[][] flights) {
		// ---------------write your code BELOW this line only! ------------------
		if(!isLegalInstance(flights)) {
			throw new UnsupportedOperationException();
		}
		int[][] permutations=generatePermutations(flights.length);
		int[] tour1=null;
		int[] tour2=null;
		for(int i=0;i<=permutations.length-1&&!ans;i++) {
			if(isSolution(flights,permutations[i])) {
				if(tour1==null) {
					tour1=permutations[i];
				}
				else if(tour2==null){
					tour2=permutations[i];
				}
				if(tour1!=null&&tour2!=null) {
					boolean ans=false;
					for(int j=0;j<=tour1.length-1&&!ans;j++) {
						
					}
					if() {
						tour2=null;
					}
					else {
						return true;
					}
				}
			}
		}
		j=0;
		tour1[j]=tour2[n-1-j]
				0 3
				1 2
				
		return false;
		// ---------------write your code ABOVE this line only! ------------------
	}
*/	
}
