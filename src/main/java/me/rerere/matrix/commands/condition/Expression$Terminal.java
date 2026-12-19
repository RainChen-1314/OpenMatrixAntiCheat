package me.rerere.matrix.commands.condition;

public abstract class Expression$Terminal implements Expression$BooleanExpression {
   public final Object value;

   @Override
   public String toString() {
      return String.format("%s", this.value);
   }

   @Override
   public Object interpret() {
      return this.value;
   }

   public Expression$Terminal(Object var1) {
      this.value = var1;
   }
}
