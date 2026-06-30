public enum Move {
    EMBER(Element.FIRE, 30),
    FLAMETHROWER(Element.FIRE, 60),
    SPLASH(Element.WATER, 20),
    THUNDERBOLT(Element.ELECTRIC, 55);

    private final Element type;
    private final int power;

    private Move(Element type, int power) {
        this.type = type;
        this.power = power;
    }

    public Element getType() {
        return this.type;
    }
    public int getPower() {
        return this.power;
    }
}