/*
 * Decompiled with CFR 0.152.
 */
package me.rerere.matrix.commands.condition;

import me.rerere.matrix.commands.condition.Expression$And;
import me.rerere.matrix.commands.condition.Expression$BooleanExpression;
import me.rerere.matrix.commands.condition.Expression$BooleanLexer;
import me.rerere.matrix.commands.condition.Expression$BooleanLexer$Symbol;
import me.rerere.matrix.commands.condition.Expression$BooleanLexer$SymbolObject;
import me.rerere.matrix.commands.condition.Expression$CmpEquals;
import me.rerere.matrix.commands.condition.Expression$CmpGreaterThan;
import me.rerere.matrix.commands.condition.Expression$CmpLessThan;
import me.rerere.matrix.commands.condition.Expression$Not;
import me.rerere.matrix.commands.condition.Expression$Number;
import me.rerere.matrix.commands.condition.Expression$Or;
import me.rerere.matrix.commands.condition.Expression$ParseException;

public class Expression$BooleanParser {
    private Expression$BooleanExpression root;
    private Expression$BooleanLexer$SymbolObject symbol;
    private final Expression$BooleanLexer lexer;

    public Expression$BooleanExpression build() {
        try {
            this.expression();
            this.root.interpret();
        }
        catch (NullPointerException nullPointerException) {
            throw new Expression$ParseException("Failed to parse: root expression is null.");
        }
        catch (Exception exception) {
            throw new Expression$ParseException(Expression$BooleanParser.jvmdowngrader$concat$build$1(exception.getClass().getSimpleName(), exception.getMessage()));
        }
        return this.root;
    }

    private /* synthetic */ void term() {
        this.factor();
        while (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.AND) {
            Expression$And expression$And = new Expression$And();
            expression$And.setLeft(this.root);
            this.factor();
            expression$And.setRight(this.root);
            this.root = expression$And;
        }
    }

    private /* synthetic */ void expression() {
        this.term();
        while (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.OR) {
            Expression$Or expression$Or = new Expression$Or();
            expression$Or.setLeft(this.root);
            this.term();
            expression$Or.setRight(this.root);
            this.root = expression$Or;
        }
    }

    private static /* synthetic */ String jvmdowngrader$concat$build$1(String string, String string2) {
        return string + ": " + string2;
    }

    private /* synthetic */ void factor() {
        this.comparison();
        if (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.NOT) {
            Expression$Not expression$Not = new Expression$Not();
            this.factor();
            expression$Not.setChild(this.root);
            this.root = expression$Not;
        } else if (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.LEFT) {
            this.expression();
            this.symbol = this.lexer.nextToken();
        }
    }

    private /* synthetic */ void constant() {
        this.symbol = this.lexer.nextToken();
        if (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.NUMBER) {
            this.root = new Expression$Number(this.symbol.getData());
            this.symbol = this.lexer.nextToken();
        }
    }

    public Expression$BooleanParser(Expression$BooleanLexer expression$BooleanLexer) {
        this.lexer = expression$BooleanLexer;
    }

    private /* synthetic */ void comparison() {
        this.constant();
        if (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.CMP_EQUALS) {
            Expression$CmpEquals expression$CmpEquals = new Expression$CmpEquals();
            expression$CmpEquals.setLeft(this.root);
            this.constant();
            expression$CmpEquals.setRight(this.root);
            this.root = expression$CmpEquals;
        } else if (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.CMP_GREATER_THAN) {
            Expression$CmpGreaterThan expression$CmpGreaterThan = new Expression$CmpGreaterThan();
            expression$CmpGreaterThan.setLeft(this.root);
            this.constant();
            expression$CmpGreaterThan.setRight(this.root);
            this.root = expression$CmpGreaterThan;
        } else if (this.symbol.getSymbol() == Expression$BooleanLexer$Symbol.CMP_LESS_THAN) {
            Expression$CmpLessThan expression$CmpLessThan = new Expression$CmpLessThan();
            expression$CmpLessThan.setLeft(this.root);
            this.constant();
            expression$CmpLessThan.setRight(this.root);
            this.root = expression$CmpLessThan;
        }
    }
}

