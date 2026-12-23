class Solution {
    public int maxel(int[] arr, int i) {
        int re = arr[i];
        for (int j = i + 1; j < arr.length; j++) {
            re = Math.max(re, arr[j]);
        }
        return re;
    }

    public int[] replaceElements(int[] arr) {
        if (arr.length == 1) {
            return new int[]{-1};
        }

        int i = 1;

        while (i < arr.length) {
            int j = i - 1;
            int ans = maxel(arr, i);
            arr[j] = ans;
            i++;
        }

        arr[arr.length - 1] = -1;
        return arr;
    }
}
