package abstr;

class Solution {
    public static void main(String[] args) {
int [] arr={2, 2, 3, 4};
int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }

        int[] freq = new int[max + 1];
        for (int i = 0; i <arr.length; i++) {
            System.out.println(++freq[arr[i]]);
        }
    }
}