package com.github.amondeshir.rustroverronremix.language.psi

import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil

fun RONNamedField?.keyTextMatches(other: CharSequence?) =
    other != null && this?.fieldName?.textMatches(other) ?: false
val RONMapEntry?.keyAsText get() = this?.mapKey?.text
fun RONMapEntry?.keyAsTextMatches(other: CharSequence?) =
    other != null && this?.mapKey?.textMatches(other) ?: false

inline fun <reified T : PsiElement> PsiElement.childOfType(): T? =
    PsiTreeUtil.getChildOfType(this, T::class.java)

/** Finds first sibling that is neither comment, nor whitespace before given element */
fun PsiElement?.getPrevNonCommentSibling(): PsiElement? =
    PsiTreeUtil.skipWhitespacesAndCommentsBackward(this)

/** Finds first sibling that is neither comment, nor whitespace after given element */
fun PsiElement?.getNextNonCommentSibling(): PsiElement? =
    PsiTreeUtil.skipWhitespacesAndCommentsForward(this)

/** Finds first sibling that is not whitespace before given element */
fun PsiElement?.getPrevNonWhitespaceSibling(): PsiElement? =
    PsiTreeUtil.skipWhitespacesBackward(this)

val PsiElement.endOffset: Int
    get() = textRange.endOffset
