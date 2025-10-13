package com.github.konstbeliakov.qodandainternshiptesttaskattempt2;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;
import com.intellij.psi.TokenType;

import static com.github.konstbeliakov.qodandainternshiptesttaskattempt2.psi.CobolTypes.*;

%%

%public
%class CobolLexer
%implements FlexLexer
%function advance
%type IElementType
%unicode
%ignorecase


WHITE_SPACE = [ \t\r\n]+
DIGIT       = [0-9]
LETTER      = [A-Za-z]
IDCHAR      = [A-Za-z0-9\-]
IDENT       = {LETTER}{IDCHAR}*
NUMBER_LIT  = {DIGIT}+

STRING_SQ   = \'[^\'\n]*\'

%%

{WHITE_SPACE}    { return TokenType.WHITE_SPACE; }

"."              { return DOT; }
"="              { return EQUALS; }
"("              { return LPAREN; }
")"              { return RPAREN; }

{STRING_SQ}      { return STRING; }
{NUMBER_LIT}     { return NUMBER; }

"DIVISION"       { return DIVISION; }
"PROGRAM-ID"     { return PROGRAM_ID; }
"IDENTIFICATION" { return IDENTIFICATION; }
"DATA"           { return DATA; }
"SECTION"        { return SECTION; }
"PIC"            { return PIC; }
"VALUE"          { return VALUE; }
"PROCEDURE"      { return PROCEDURE; }
"PERFORM"        { return PERFORM; }
"VARYING"        { return VARYING; }
"FROM"           { return FROM; }
"BY"             { return BY; }
"UNTIL"          { return UNTIL; }
"STOP"           { return STOP; }
"RUN"            { return RUN; }
"DISPLAY"        { return DISPLAY; }
"WORKING-STORAGE" { return WORKING_STORAGE; }

{IDENT}          { return IDENTIFIER; }

.                { return TokenType.BAD_CHARACTER; }
