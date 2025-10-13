package com.github.konstbeliakov.qodandainternshiptesttaskattempt2

import com.intellij.lang.Language

class CobolLanguage : Language("Cobol") {
    companion object {
        @JvmStatic
        val INSTANCE = CobolLanguage()
    }
}