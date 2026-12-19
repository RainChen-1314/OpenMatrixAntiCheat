package me.rerere.matrix.commands.condition;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.NotNull;

public class Expression {
   private final Expression$BooleanExpression expression;

   @Override
   public String toString() {
      return this.expression.toString();
   }

   public boolean evaluate() {
      return (Boolean)this.expression.interpret();
   }

   public Expression(@NotNull String var1) {
      Expression$BooleanLexer var2 = new Expression$BooleanLexer(var1);
      Expression$BooleanParser var3 = new Expression$BooleanParser(var2);
      this.expression = var3.build();
   }
}
