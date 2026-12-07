// class Solution {
//     public int maxLength(int[] nums) {
//         int res=0;
//         res=findArrayGcd(nums)*findArrayLcm(nums);
//         return res;
//     }
//        public static int findArrayGcd(int[] arr) {
//         int result = arr[0];
//         for (int i = 1; i < arr.length; i++) {
//             result = findGcd(result, arr[i]);
            
//             // Optimization: If GCD becomes 1, it won't change further
//             if (result == 1) {
//                 return 1;
//             }
//         }
//         return result;
//     }

//     // Method to find LCM of an entire array
//     public static int findArrayLcm(int[] arr) {
//         int result = arr[0];
//         for (int i = 1; i < arr.length; i++) {
//             result = findLcm(result, arr[i]);
//         }
//         return result;
//     }
//         public static int findGcd(int a, int b) {
//         while (b != 0) {
//              temp = b;
//             b = a % b;
//             a = temp;
//         }
//         return a;
//     }

//     // Helper method to find LCM of two numbers
//     public static int findLcm(int a, int b) {
//         if (a == 0 || b == 0) return 0;
//         // Divide before multiplying to prevent integer overflow
//         return (a / findGcd(a, b)) * b;
//     }
// }
class Solution {
    public int maxLength(int[] nums) {
        int maxLen = 0;
        int n = nums.length;

        // Check every possible subarray starting at index i
        for (int i = 0; i < n; i++) {
            long prod = 1;
            int gcd = nums[i];
            int lcm = nums[i];

            for (int j = i; j < n; j++) {
                prod *= nums[j];
                gcd = findGcd(gcd, nums[j]);
                lcm = findLcm(lcm, nums[j]);

                // Check if the subarray satisfies the problem condition
                if (prod == (long) gcd * lcm) {
                    maxLen = Math.max(maxLen, j - i + 1);
                }

                // Optimization: Since nums[k] <= 10 on LeetCode, max LCM is 2520.
                // Stop early if prod exceeds 2520 to prevent long overflow.
                if (prod > 2520) {
                    break;
                }
            }
        }
        return maxLen;
    }

    public int findGcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public int findLcm(int a, int b) {
        return (a / findGcd(a, b)) * b;
    }
}
