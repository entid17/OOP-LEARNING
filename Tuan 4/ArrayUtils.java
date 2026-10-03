class ArrayUtils {
    public static <T> void swap(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    public static <T extends Comparable<T>> void sort(T[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                // array[j] > array[j + 1] -> đổi chỗ
                if (array[j].compareTo(array[j + 1]) > 0) {
                    swap(array, j, j + 1);
                }
            }
        }
    }
}

class Student2 implements Comparable<Student2> {
    private String name;

    public Student2(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int compareTo(Student2 other) {
        return this.name.compareTo(other.name);
    }

    public String toString() {
        return name;
    }
}

class Sort {
    public static void main(String[] args) {

        Integer[] intArr = {5, 1, 3, 2};
        ArrayUtils.sort(intArr);
        for (int i = 0; i < intArr.length; i++) {
            System.out.print(intArr[i] + (i < intArr.length - 1 ? " " : ""));
        }
        System.out.println();

        String[] strArr = {"Java", "C++", "Python"};
        ArrayUtils.sort(strArr);
        for (int i = 0; i < strArr.length; i++) {
            System.out.print(strArr[i] + (i < strArr.length - 1 ? " " : ""));
        }
        System.out.println();

        Student2[] studentArr = {
                new Student2("Nam"),
                new Student2("An"),
                new Student2("Binh")
        };
        ArrayUtils.sort(studentArr);
        for (int i = 0; i < studentArr.length; i++) {
            System.out.print(studentArr[i] + (i < studentArr.length - 1 ? " " : ""));
        }
        System.out.println();
    }
}