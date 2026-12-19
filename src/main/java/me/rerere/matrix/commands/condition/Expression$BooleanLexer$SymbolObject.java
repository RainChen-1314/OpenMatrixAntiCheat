package me.rerere.matrix.commands.condition;

import me.rerere.matrix.thirdparty.org.jetbrains.annotations.Nullable;

public class Expression$BooleanLexer$SymbolObject {
   private final Double data;
   private final Expression$BooleanLexer$Symbol symbol;

   public Expression$BooleanLexer$Symbol getSymbol() {
      return this.symbol;
   }

   public Expression$BooleanLexer$SymbolObject(Expression$BooleanLexer$Symbol var1, @Nullable Double var2) {
      this.symbol = var1;
      this.data = var2 == null ? 0.0 : var2;
   }

   public double getData() {
      return this.data != null ? this.data : 0.0;
   }
}
