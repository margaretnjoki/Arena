public enum Element {
    FIRE("\uD83D\uDD25", 40),
    WATER("\uD83D\uDCA7", 35),
    GRASS("\uD83C\uDF3F", 30),
    ELECTRIC("⚡", 45);

    private final String emoji;
    private final int basePower;

  private   Element(String emoji, int basePower) {
        this.emoji = emoji;
        this.basePower = basePower;
    }

    public String getEmoji(){
      return this.emoji;
    }
    public int getBasePower(){
      return this.basePower;
    }

}
