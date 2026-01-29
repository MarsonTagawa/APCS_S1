/* 
    Lecture note example - Methods
*/

class LectureMethod{
    public static int squared(int a) {
        return a * a;
    }

    public static int absolute(int a) {
        return (a > 0 ? a : -a);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("num1:");
        int num1 = sc.nextInt();
        System.out.println("num2:");
        int num2 = sc.nextInt();

        System.out.println("abs num1: " + absolute(num1));
        System.out.println("abs num2: " + absolute(num2));
        System.out.println("sq num1: " + squared(num1));
        System.out.println("sq num2: " + squared(num2));
    }
}