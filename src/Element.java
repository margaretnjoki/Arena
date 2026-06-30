public enum Element {
    FIRE("\uD83D\uDD25", 40),
    WATER("\uD83D\uDCA7", 35),
    GRASS("\uD83C\uDF3F", 30),
    ELECTRIC("⚡", 45);

    private final String emoji;
    private final int basePower;

  private Element(String emoji, int basePower) {
        this.emoji = emoji;
        this.basePower = basePower;
    }

    public String getEmoji(){
      return this.emoji;
    }
    public int getBasePower(){
      return this.basePower;
    }

    public boolean beats(Element other){
      switch (this){
          case FIRE :
              return other==GRASS;
          case WATER:
              return other==FIRE;
          case GRASS:
              return other==WATER;
          case ELECTRIC:
              return other==WATER;
          default:
              return false;
      }

    }

    public static void battle(Element a, Element b){
        System.out.println(a.getEmoji() + " " + a.name() + "vs" + b.getEmoji() + " " + b.name());
        if (a.beats(b)){
            System.out.println(a.name() + "Wins!");
        } else if (b.beats(a)) {
            System.out.println(b.name() + "Wins");

        }else{
            System.out.println("draw/no advantage");
        }
        battle(Element.FIRE, Element.GRASS);
        battle(Element.WATER, Element.ELECTRIC);
        battle(Element.FIRE, Element.FIRE);
    }
}
