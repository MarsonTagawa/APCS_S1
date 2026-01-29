/*
    Lecture note example - Random!!
*/
 
class LectureRandom{
    public static void main(String args[]) {
        String a = "10";
        System.out.println(a[1]);
        System.out.println((int) (Math.random() * 5)); //0,5
        System.out.println((int) (Math.random() * 20 + 15)); //15,35
        System.out.println((int) (Math.random() * (15235 - 5234)+5234)); //5234,15235
        
        
        int low = (int) (Math.random() * (30 - 80)+80);
        int high = (int) (Math.random() * (90-140)+140);
        
        int c = (int)(Math.random()*(high-low)+low);
	}
}
