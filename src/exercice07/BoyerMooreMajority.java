package exercice07;

public class BoyerMooreMajority {

    public static int elementMajoritaire(int[] t) {
        if (t.length == 0)
            return -1;

        int count = 0;
        int candidate = 0;

        for (int i : t) {
            if (count == 0) {
                candidate = i;
                count = 1;
            } else if (i == candidate) {
                count++;
            } else {
                count--;
            }
        }

        int occurences = 0;
        for (int i : t) {
            if (i == candidate) {
                occurences++;
            }
        }

        if (occurences > t.length / 2) {
            return candidate;
        } else {
            return -1;
        }

    }

    public static void main(String[] args) {
        System.out.println(elementMajoritaire(new int[] { 3, 3, 4, 3, 5 })); // 3
        System.out.println(elementMajoritaire(new int[] { 1, 2, 3, 4 })); // -1
        System.out.println(elementMajoritaire(new int[] { 2, 2, 1, 2, 3, 2, 2 })); // 2
        System.out.println(elementMajoritaire(new int[] { 1, 1, 2, 2 })); // -1
        System.out.println(elementMajoritaire(new int[] { 7 })); // 7
    }

}
