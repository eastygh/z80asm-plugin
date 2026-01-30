package ru.easty.idea.plugin.z80.asm.psi;

import com.intellij.openapi.util.TextRange;
import com.intellij.psi.*;
import com.intellij.util.IncorrectOperationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Z80LabelReference extends PsiReferenceBase<PsiElement> implements PsiPolyVariantReference {

    private final String labelName;

    public Z80LabelReference(@NotNull PsiElement element, TextRange rangeInElement) {
        super(element, rangeInElement);
        this.labelName = element.getText().substring(rangeInElement.getStartOffset(), rangeInElement.getEndOffset());
    }

    @Override
    public ResolveResult @NotNull [] multiResolve(boolean incompleteCode) {
        PsiFile file = myElement.getContainingFile();
        if (file == null) return ResolveResult.EMPTY_ARRAY;

        return file.getChildren().length > 0
            ? findLabels(file)
            : ResolveResult.EMPTY_ARRAY;
    }

    private ResolveResult[] findLabels(PsiFile file) {
        java.util.List<ResolveResult> results = new java.util.ArrayList<>();
        findLabelsRecursive(file, results);
        return results.toArray(ResolveResult.EMPTY_ARRAY);
    }

    private void findLabelsRecursive(PsiElement element, java.util.List<ResolveResult> results) {
        for (PsiElement child : element.getChildren()) {
            if (child instanceof Z80LabelDefinition) {
                Z80LabelDefinition label = (Z80LabelDefinition) child;
                if (labelName.equals(label.getLabelName())) {
                    results.add(new PsiElementResolveResult(child));
                }
            }
            findLabelsRecursive(child, results);
        }
    }

    @Override
    public @Nullable PsiElement resolve() {
        ResolveResult[] results = multiResolve(false);
        return results.length == 1 ? results[0].getElement() : null;
    }

    @Override
    public PsiElement handleElementRename(@NotNull String newElementName) throws IncorrectOperationException {
        // TODO: Implement rename
        return myElement;
    }
}
