import java.util.Random;

void main() {
    int[] numbers = new int[100000];
    Random random = new Random();
    Set<Integer> set = new HashSet<>();
    int index = 0;
    while (set.size() < 100000){
        set.add(random.nextInt(100000));
    }
    for (Integer x : set){
        numbers[index++] = x;
    }

    StopWatch sw = new StopWatch();

    System.out.println("Đang sắp xếp!!");
    sw.start();

    selectionSort(numbers);

    sw.stop();

    System.out.println("Thời gian thực thi: " + sw.getElapsedTime() + " ms");
}

public static void selectionSort(int[] arr) {
    int n = arr.length;
    for (int i = 0; i < n - 1; i++) {
        int minIdx = i;
        for (int j = i + 1; j < n; j++) {
            if (arr[j] < arr[minIdx]) {
                minIdx = j;
            }
        }
        int temp = arr[minIdx];
        arr[minIdx] = arr[i];
        arr[i] = temp;
    }
}
