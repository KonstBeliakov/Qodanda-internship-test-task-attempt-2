package com.github.konstbeliakov.qodandainternshiptesttaskattempt2


import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

class CobolFileType : LanguageFileType(CobolLanguage.INSTANCE) {
    companion object {
        @JvmStatic
        val INSTANCE = CobolFileType()
    }

    override fun getName() = "Cobol File"
    override fun getDescription() = "COBOL language file"
    override fun getDefaultExtension() = "cbl"
    override fun getIcon(): Icon? = CobolIcons.FILE
}