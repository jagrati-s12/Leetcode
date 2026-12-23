class Solution {
    public int[] replaceElements(int[] arr) {
        int mr = -1;
        for (int i = arr.length - 1; i >= 0; i--) {
            int cu = arr[i];
            arr[i] = mr;
            mr = Math.max(mr, cu);
        }

        return arr;
    }
}
