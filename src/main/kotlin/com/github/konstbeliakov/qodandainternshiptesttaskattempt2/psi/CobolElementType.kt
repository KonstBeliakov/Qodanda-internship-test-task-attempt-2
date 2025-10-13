package com.github.konstbeliakov.qodandainternshiptesttaskattempt2.psi

import com.github.konstbeliakov.qodandainternshiptesttaskattempt2.CobolLanguage
import com.intellij.psi.tree.IElementType

class CobolElementType(debugName: String) : IElementType(debugName, CobolLanguage.Companion.INSTANCE)