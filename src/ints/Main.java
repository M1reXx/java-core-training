void main() {
    int[] numbers = {99, 4, -2, 7, 10, -5, 3, 8};

    int sum = 0;
    int count = 0;
    int max = 0;

    for (int i = 0; i < numbers.length; i++) {
        if (numbers[i] > 0) {
            sum += numbers[i];
        }

        if (numbers[i] % 2 == 0) {
            count += 1;
        }

        if (numbers[i] > max) {
            max = numbers[i];
        }
    }

    System.out.println("Sum: " + sum);
    System.out.println("Count: " + count);
    System.out.println("Max: " + max);
}


//сумму положительных чисел;
//количество чётных чисел;
//максимальное число