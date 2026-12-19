
public class TowerOfHanoi {

    public static long solve(int noOfDisks, int from, int to, int Aux) {

        if (noOfDisks == 1) {
            System.out.println("move Disk " + noOfDisks + "from rod" + from + "to rod" + to);
            return 1;
        }
        long count = solve(noOfDisks - 1, from, Aux, to);
        System.out.println("move disk" + noOfDisks + "from rod" + from + "to rod" + to);
        count++;
        count += solve(noOfDisks - 1, Aux, to, from);
        return count;
    }

    public static void main(String[] args) {

        int noOfDisks = 4;
        long totalMoves = solve(noOfDisks, 1, 2, 3);

        System.out.println("Total Movies : " + totalMoves);
    }
}
