package com.github.konstbeliakov.qodandainternshiptesttaskattempt2.psi

import com.intellij.psi.tree.IElementType
import com.github.konstbeliakov.qodandainternshiptesttaskattempt2.CobolLanguage

class CobolTokenType(debugName: String) : IElementType(debugName, CobolLanguage.INSTANCE) {
    override fun toString(): String = "CobolTokenType." + super.toString()
}
