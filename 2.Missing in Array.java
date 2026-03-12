2.Missing in Array :

class Solution {
    int missingNum(int arr[]) {
        int n = arr.length + 1;

        long totalSum = (long) n * (n + 1) / 2;
        long arraySum = 0;

        for (int i = 0; i < arr.length; i++) {
            arraySum += arr[i];
        }

        long missingNumber = totalSum - arraySum;
        return (int) missingNumber;
    }
}