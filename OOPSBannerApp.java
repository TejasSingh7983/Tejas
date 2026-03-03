
public class OOPSBannerApp {

    public static class CharacterPatternMap {

        // Instance Variables (Immutable)
        private final char character;
        private final String[] pattern;

        /**
         * Constructor to initialize character and pattern.
         *
         * @param character the character representation
         * @param pattern   7-line banner pattern
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Getter method to retrieve character.
         *
         * @return character
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Getter method to retrieve banner pattern.
         *
         * @return String[] pattern
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    /* =========================================================
       Part 3 – Outer Class Utility Static Methods
       ========================================================= */

    /**
     * Builds banner pattern for letter O.
     *
     * @return 7-line pattern of O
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
     * Builds banner pattern for letter P.
     *
     * @return 7-line pattern of P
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
     * Builds banner pattern for letter S.
     *
     * @return 7-line pattern of S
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

    public static void main(String[] args) {

        // Create CharacterPatternMap Objects
        CharacterPatternMap o = new CharacterPatternMap('O', getOPattern());
        CharacterPatternMap p = new CharacterPatternMap('P', getPPattern());
        CharacterPatternMap s = new CharacterPatternMap('S', getSPattern());

        // Array of Objects (O, O, P, S)
        CharacterPatternMap[] characters = {o, o, p, s};

        // Render Banner using StringBuilder
        for (int row = 0; row < 7; row++) {

            StringBuilder lineBuilder = new StringBuilder();

            for (CharacterPatternMap cp : characters) {
                lineBuilder.append(cp.getPattern()[row]).append(" ");
            }

            System.out.println(lineBuilder.toString());
        }
    }
}
