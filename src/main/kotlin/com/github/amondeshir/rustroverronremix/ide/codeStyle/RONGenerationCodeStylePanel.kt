package com.github.amondeshir.rustroverronremix.ide.codestyle

import com.intellij.application.options.CodeStyleAbstractPanel
import com.intellij.application.options.codeStyle.CommenterForm
import com.intellij.lang.Language
import com.intellij.openapi.application.ApplicationBundle
import com.intellij.openapi.editor.colors.EditorColorsScheme
import com.intellij.openapi.editor.highlighter.EditorHighlighter
import com.intellij.openapi.fileTypes.FileType
import com.intellij.openapi.fileTypes.UnknownFileType
import com.intellij.psi.codeStyle.CodeStyleSettings
import com.intellij.ui.IdeBorderFactory
import com.intellij.util.ui.JBInsets
import javax.swing.JComponent

/** "Code Generation" tab with the commenter options, replacing the platform panel that moved into the XML plugin in 2026.3. */
class RONGenerationCodeStylePanel(settings: CodeStyleSettings, language: Language) : CodeStyleAbstractPanel(settings) {
    private val commenterForm = CommenterForm(language)

    init {
        commenterForm.commenterPanel.border =
            IdeBorderFactory.createTitledBorder("Comments", true, JBInsets(10, 10, 10, 10))
    }

    override fun getTabTitle(): String = ApplicationBundle.message("title.code.generation")

    override fun getRightMargin() = 0

    override fun createHighlighter(scheme: EditorColorsScheme): EditorHighlighter? = null

    override fun getFileType(): FileType = UnknownFileType.INSTANCE

    override fun getPreviewText(): String? = null

    override fun apply(settings: CodeStyleSettings) = commenterForm.apply(settings)

    override fun isModified(settings: CodeStyleSettings) = commenterForm.isModified(settings)

    override fun getPanel(): JComponent = commenterForm.commenterPanel

    override fun resetImpl(settings: CodeStyleSettings) = commenterForm.reset(settings)
}
