public class main {
    public static void main(String[] args) {
        Element e=Element.FIRE;
        System.out.println(e);
        System.out.println(e==Element.FIRE);
        System.out.println();

        System.out.println(Element.ELECTRIC.getEmoji()+"  power " + Element.ELECTRIC.getBasePower());
    }

}
