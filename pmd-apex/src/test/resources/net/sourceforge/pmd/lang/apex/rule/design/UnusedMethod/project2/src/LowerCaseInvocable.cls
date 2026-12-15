/*
 * BSD-style license; for more info see http://pmd.sourceforge.net/license.html
 */

public class LowerCaseInvocable {
    private static void helper() {}

    // Apex annotations are case-insensitive
    @invocablemethod
    public static void run(List<String> values) {
        helper();
    }
}
