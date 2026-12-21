public class STARAPP {
    public static void main(String x[]) {

        for (int i = 1; i <= 6; i++) {

            for (int j = 1; j <= 6; j++) {

                if (i == 1 || i == 6) {
                    System.out.print("* ");
                }

                else if (i == 2 || i == 5) {

                    if (j >= 2 && j <= 5)
                        System.out.print("* ");
                    else
                        System.out.print("  ");
                }

                else {

                    if (j == 3 || j == 4)
                        System.out.print("* ");
                    else
                        System.out.print("  ");
                }
            }

            System.out.println("  ");
        }
    }
}