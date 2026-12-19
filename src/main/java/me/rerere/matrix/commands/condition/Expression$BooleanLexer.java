package me.rerere.matrix.commands.condition;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StreamTokenizer;
import java.io.StringReader;
import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class Expression$BooleanLexer {
   @NotNull
   private final StreamTokenizer input;

   @NotNull
   public Expression$BooleanLexer$SymbolObject nextToken() {
      Double var2 = null;

      Expression$BooleanLexer$Symbol var1;
      try {
         int var3 = this.input.nextToken();
         switch (var3) {
            case -2:
               var1 = Expression$BooleanLexer$Symbol.NUMBER;
               var2 = this.input.nval;
               break;
            case -1:
               var1 = Expression$BooleanLexer$Symbol.EOF;
               break;
            case 10:
               var1 = Expression$BooleanLexer$Symbol.EOL;
               break;
            case 33:
               var1 = Expression$BooleanLexer$Symbol.NOT;
               break;
            case 38:
               var1 = Expression$BooleanLexer$Symbol.AND;
               break;
            case 40:
               var1 = Expression$BooleanLexer$Symbol.LEFT;
               break;
            case 41:
               var1 = Expression$BooleanLexer$Symbol.RIGHT;
               break;
            case 60:
               var1 = Expression$BooleanLexer$Symbol.CMP_LESS_THAN;
               break;
            case 61:
               var1 = Expression$BooleanLexer$Symbol.CMP_EQUALS;
               break;
            case 62:
               var1 = Expression$BooleanLexer$Symbol.CMP_GREATER_THAN;
               break;
            case 124:
               var1 = Expression$BooleanLexer$Symbol.OR;
               break;
            default:
               throw new RuntimeException("Lexer error: Got an invalid token");
         }
      } catch (IOException var4) {
         var1 = Expression$BooleanLexer$Symbol.EOF;
      }

      return new Expression$BooleanLexer$SymbolObject(var1, var2);
   }

   public Expression$BooleanLexer(@NotNull String var1) {
      this.input = new StreamTokenizer(new BufferedReader(new StringReader(var1)));
      this.input.resetSyntax();
      this.input.wordChars(97, 122);
      this.input.wordChars(65, 90);
      this.input.whitespaceChars(0, 32);
      this.input.whitespaceChars(10, 9);
      this.input.ordinaryChar(40);
      this.input.ordinaryChar(41);
      this.input.ordinaryChar(38);
      this.input.ordinaryChar(124);
      this.input.ordinaryChar(33);
      this.input.ordinaryChar(62);
      this.input.ordinaryChar(61);
      this.input.ordinaryChar(60);
      this.input.parseNumbers();
   }
}
