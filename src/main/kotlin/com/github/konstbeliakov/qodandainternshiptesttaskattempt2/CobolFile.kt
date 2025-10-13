package com.github.konstbeliakov.qodandainternshiptesttaskattempt2

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.psi.FileViewProvider

class CobolFile(viewProvider: FileViewProvider)
    : PsiFileBase(viewProvider, CobolLanguage.INSTANCE) {
    override fun getFileType() = CobolFileType.INSTANCE
}
