import easy.RemoveElement;

public class Main {
    public static void main(String[] args) {
        RemoveElement rm = new RemoveElement();
        System.out.println(rm.removeElement(new int[]{3,2,2,3}, 3));
        System.out.println(rm.removeElement(new int[]{0,1,2,2,3,0,4,2}, 2));
    }
}