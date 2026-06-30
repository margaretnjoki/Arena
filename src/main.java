public class main {
    public static void main(String[] args) {
        Element e=Element.FIRE;
        System.out.println(e);
        System.out.println(e==Element.FIRE);
        System.out.println();

        System.out.println(Element.ELECTRIC.getEmoji()+"  power " + Element.ELECTRIC.getBasePower());
        System.out.println();

        System.out.println(Element.FIRE.beats(Element.GRASS));
        System.out.println(Element.GRASS.beats(Element.FIRE));
        System.out.println();

        for (Element el: Element.values()){
            System.out.println(el.getEmoji() + " " + el.name());
        }
        System.out.println(Element.GRASS.ordinal());
        System.out.println();

        Element fromText=Element.valueOf("WATER");
        System.out.println(fromText.getEmoji());
        System.out.println();

        for (Move val: Move.values()){
            System.out.println(val);
        }

    }

}
