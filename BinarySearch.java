public class BinarySearch {

    // 1) Vùng khai báo thuộc tính (biến static, constant…)
    static int[] list = {
            2, 4, 7, 10, 11, 45, 50,
            59, 60, 66, 69, 70, 79
    };

    // 2) Phương thức tìm kiếm nhị phân
    static int binarySearch(int[] list, int key) {
        int low = 0;
        int high = list.length - 1;

        while (high >= low) {
            int mid = (low + high) / 2;

            if (key < list[mid])
                high = mid - 1;
            else if (key == list[mid])
                return mid;
            else
                low = mid + 1;
        }
        return -1; // không tìm thấy
    }

    // 3) Phương thức main - điểm vào chương trình
    public static void main(String[] args) {
        System.out.println(binarySearch(list, 2));   // 0
        System.out.println(binarySearch(list, 11));  // 4
        System.out.println(binarySearch(list, 79));  //12
        System.out.println(binarySearch(list, 1));   //-1
        System.out.println(binarySearch(list, 5));   //-1
        System.out.println(binarySearch(list, 80));  //-1
    }
}
