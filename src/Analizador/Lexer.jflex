package Analizador;

import java.util.LinkedList;
import java_cup.runtime.Symbol;
import Reporte.Errores;
%%

%class Lexer
%public
%unicode
%cup
%line
%char
%ignorecase

%{
    public LinkedList<String> lexicalErrors = new LinkedList<>();
%}

%%

"CONJ"             { return new Symbol(sym.CONJUNTO, yyline, (int) yychar, yytext()); }
"EVALUAR"             { return new Symbol(sym.EVALUACION, yyline, (int) yychar, yytext()); }
"OPERA"        { return new Symbol(sym.OPERACION, yyline, (int) yychar, yytext()); }
"U"                { return new Symbol(sym.UNION, yyline, (int) yychar, yytext()); }
"&"                { return new Symbol(sym.INTERSECCION, yyline, (int) yychar, yytext()); }
"-"                { return new Symbol(sym.MENOS, yyline, (int) yychar, yytext()); }
"^"                { return new Symbol(sym.COMPLEMENTO, yyline, (int) yychar, yytext()); }
">"                { return new Symbol(sym.MAYOR, yyline, (int) yychar, yytext()); }
"~"                { return new Symbol(sym.RANGO, yyline, (int) yychar, yytext()); }
"{"              { return new Symbol(sym.LLAVEIZQUIERDA, yyline, (int) yychar, yytext()); }
"}"              { return new Symbol(sym.LLAVEDERECHA, yyline, (int) yychar, yytext()); }
"("              { return new Symbol(sym.PARENTESISIZQUIERDO, yyline, (int) yychar, yytext()); }
")"              { return new Symbol(sym.PARENTESISDERECHO, yyline, (int) yychar, yytext()); }
":"              { return new Symbol(sym.DOSPUNTOS, yyline, (int) yychar, yytext()); }
";"              { return new Symbol(sym.PYC, yyline, (int) yychar, yytext()); }
","              { return new Symbol(sym.COMA, yyline, (int) yychar, yytext()); }
[!-~]   { 
                    Reporte.Tokens.GuardarTokes(String.valueOf(yytext()),"elemento",String.valueOf(yycolumn),String.valueOf(yyline));
                    return new Symbol(sym.ELEMENTO, yyline, (int) yychar, yytext()); 

                 }
[0-9A-Za-z_]+    { 
                   Reporte.Tokens.GuardarTokes(String.valueOf(yytext()),"variable",String.valueOf(yycolumn),String.valueOf(yyline)); 
                   return new Symbol(sym.VARIABLE, yyline, (int) yychar, yytext()); 
                 }
[#][^\n]*        {}
[<][!]([^!]|\![^>])*[!][>] {}
[ \t\n\r\f]+     {}

.               { lexicalErrors.add("Illegal character '" + yytext() + "' at line " + yyline + ", column " + yychar); 
                   System.out.println("Error Lexico: " + yytext() + " | Fila:" + yyline + " | Columna: " + yycolumn);
                   Reporte.Errores.GuardarError(String.valueOf(yytext()),"Error Léxico: Carácter no reconocido",String.valueOf(yycolumn),String.valueOf(yyline));                 
                 }