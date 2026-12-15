/*
 * BSD-style license; for more info see http://pmd.sourceforge.net/license.html
 */

public class InvocableActions {
    private static void helper() {}

    // called from a Flow or an Agentforce action, so it has no Apex callers (#5897)
    @InvocableMethod(label='Close cases')
    public static void closeCases(List<Id> caseIds) {
        helper();
    }

    public static void reallyUnused() {
        helper();
    }
}
