package com.github.konstbeliakov.qodandainternshiptesttaskattempt2

import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.TokenType
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet
import com.github.konstbeliakov.qodandainternshiptesttaskattempt2.psi.CobolTypes
import com.github.konstbeliakov.qodandainternshiptesttaskattempt2.parser.CobolParser

class CobolParserDefinition : ParserDefinition {
    override fun createLexer(project: com.intellij.openapi.project.Project?): Lexer =
        CobolLexerAdapter()

    override fun createParser(project: com.intellij.openapi.project.Project?): PsiParser =
        CobolParser()

    override fun getFileNodeType(): IFileElementType = FILE

    override fun getWhitespaceTokens(): TokenSet = TokenSet.create(TokenType.WHITE_SPACE)

    override fun getCommentTokens(): TokenSet = TokenSet.EMPTY

    override fun getStringLiteralElements(): TokenSet =
        TokenSet.create(CobolTypes.STRING) // этот токен определим в .flex/.bnf

    override fun createElement(node: ASTNode): PsiElement =
        com.github.konstbeliakov.qodandainternshiptesttaskattempt2.psi.CobolTypes.Factory.createElement(node)

    override fun createFile(viewProvider: FileViewProvider): PsiFile = CobolFile(viewProvider)

    companion object {
        @JvmStatic val FILE = IFileElementType(CobolLanguage.INSTANCE)
    }
}
