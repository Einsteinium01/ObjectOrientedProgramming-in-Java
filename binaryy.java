public class binaryy {

    public int binarySearch(int arr[], int l, int r, int x) {
        while(l<r){
            int m = l + (r - l) / 2;
            if (arr[m] == x)
                return m;
            if (arr[m] < x)
                l = m + 1;
            else
                r = m - 1;
        }
        return -1;
    }

    public static void main(String args[]) {
        binaryy ob = new binaryy();
        int arr[] = { 2, 4, 6, 8, 10 };
        int n = arr.length;
        int x = 6;
        int result = ob.binarySearch(arr, 0, n - 1, x);
        if (result == -1)
            System.out.println("Element not found in the array");
        else
            System.out.println("Element found at index: " + result);
    }
}
