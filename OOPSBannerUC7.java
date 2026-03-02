
public class OOPSBannerUC7 {


    public static class CharacterPatternMap {

        private final char character;
        private final String[] pattern;

        /**
         * Constructor to initialize character and its pattern.
         *
         * @param character the character representation
         * @param pattern   the 7-line banner pattern
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Returns the character.
         *
         * @return character
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Returns the banner pattern.
         *
         * @return 7-line pattern array
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Utility method to build O pattern.
     *
     * @return String[] representing O
     */
    public static String[] getOPattern() {
        return new String[]{
                "  *****  ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                "  *****  "
        };
    }

    /**
     * Utility method to build P pattern.
     *
     * @return String[] representing P
     */
    public static String[] getPPattern() {
        return new String[]{
                "  ****** ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        };
    }

    /**
     * Utility method to build S pattern.
     *
     * @return String[] representing S
     */
    public static String[] getSPattern() {
     return new String[]{
                "  *****  ",
                " *     * ",
                " *       ",
                "  *****  ",
                "       * ",
                " *     * ",
                "  *****  "
        };
    }

    /**
     * Main method – Entry point of application
     */
    public static void main(String[] args) {

        // Create CharacterPatternMap objects
        CharacterPatternMap o = new CharacterPatternMap('O', getOPattern());
        CharacterPatternMap p = new CharacterPatternMap('P', getPPattern());
        CharacterPatternMap s = new CharacterPatternMap('S', getSPattern());

        // Array of objects (O, O, P, S)
        CharacterPatternMap[] characters = {o, o, p, s};

        // Build banner using StringBuilder
        for (int row = 0; row < 7; row++) {

            StringBuilder lineBuilder = new StringBuilder();

            for (CharacterPatternMap cp : characters) {
                lineBuilder.append(cp.getPattern()[row]).append(" ");
            }

            System.out.println(lineBuilder.toString());
        }
    }
}