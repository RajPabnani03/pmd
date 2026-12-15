/*
 * BSD-style license; for more info see http://pmd.sourceforge.net/license.html
 */

package net.sourceforge.pmd.lang.apex.rule.design;

import net.sourceforge.pmd.lang.apex.ast.ASTAnnotation;
import net.sourceforge.pmd.lang.apex.ast.ASTMethod;
import net.sourceforge.pmd.lang.apex.ast.ASTModifierNode;
import net.sourceforge.pmd.lang.apex.rule.AbstractApexRule;
import net.sourceforge.pmd.reporting.RuleContext;

import com.nawforce.pkgforce.diagnostics.UNUSED_CATEGORY;

public class UnusedMethodRule extends AbstractApexRule {

    @Override
    public Object visit(ASTMethod node, Object data) {
        // Invocable methods are called by Flows, Process Builder, Agentforce actions and the
        // REST API, none of which are visible to Apex Language Server. Never report them.
        if (isInvocableMethod(node)) {
            return null;
        }

        RuleContext ctx = (RuleContext) data;

        // Check if any 'Unused' Issues align with this method
        node.getRoot().getGlobalIssues().stream()
            .filter(issue -> issue.rule().name().equals(UNUSED_CATEGORY.name()))
            .filter(issue -> issue.fileLocation().startLineNumber() == node.getBeginLine())
            .filter(issue -> issue.fileLocation().endLineNumber() <= node.getBeginLine())
            .forEach(issue -> ctx.addViolation(node));
        return null;
    }

    private static boolean isInvocableMethod(ASTMethod node) {
        ASTModifierNode modifiers = node.getModifiers();
        return modifiers != null
            && modifiers.children(ASTAnnotation.class)
                        .any(annotation -> "InvocableMethod".equals(annotation.getName()));
    }
}
