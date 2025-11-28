package eapli.shodrone.dsl.lang.figure;

import eapli.shodrone.dsl.lang.figure.concept.expression.ColorExpression;
import eapli.shodrone.dsl.lang.figure.concept.expression.NumericExpression;
import eapli.shodrone.dsl.lang.figure.concept.expression.TupleExpression;
import eapli.shodrone.dsl.lang.figure.concept.expression.VariableExpression;
import lombok.AllArgsConstructor;
import eapli.shodrone.dsl.autogen.figure.DSLversionBaseVisitor;
import eapli.shodrone.dsl.autogen.figure.DSLversionParser;
import eapli.shodrone.dsl.lang.figure.concept.Expression;
import eapli.shodrone.dsl.lang.figure.concept.Variable;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Color;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Distance;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Position;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Velocity;

import java.util.Map;

@AllArgsConstructor
public class ExpressionVisitor extends DSLversionBaseVisitor<Expression> {

    private Map<String, Variable> variableMap;

    @Override
    public Expression visitIncExpression(DSLversionParser.IncExpressionContext ctx) {
        Expression e = visit(ctx.primaryExpression());
        try {
            return e.inc();
        } catch (ModelingException ex) {
            throw new DSLException("Cannot operate over expression", ex, ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }
    }

    @Override
    public Expression visitDecExpression(DSLversionParser.DecExpressionContext ctx) {
        Expression e = visit(ctx.primaryExpression());
        try {
            return e.dec();
        } catch (ModelingException ex) {
            throw new DSLException("Cannot operate over expression", ex, ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }
    }

    @Override
    public Expression visitMultExpression(DSLversionParser.MultExpressionContext ctx) {
        Expression l = visit(ctx.left);
        Expression r = visit(ctx.right);
        try {
            return l.multiplication(r);
        } catch (ModelingException ex) {
            throw new DSLException("Cannot operate over expression", ex, ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }
    }

    @Override
    public Expression visitDivExpression(DSLversionParser.DivExpressionContext ctx) {
        Expression l = visit(ctx.left);
        Expression r = visit(ctx.right);
        try {
            return l.division(r);
        } catch (ModelingException ex) {
            throw new DSLException("Cannot operate over expression", ex, ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }
    }

    @Override
    public Expression visitPlusExpression(DSLversionParser.PlusExpressionContext ctx) {
        Expression l = visit(ctx.left);
        Expression r = visit(ctx.right);
        try {
            return l.addition(r);
        } catch (ModelingException ex) {
            throw new DSLException("Cannot operate over expression", ex, ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }
    }

    @Override
    public Expression visitNegateExpression(DSLversionParser.NegateExpressionContext ctx) {
        Expression e = visit(ctx.primaryExpression());
        try {
            return e.minus();
        } catch (ModelingException ex) {
            throw new DSLException("Cannot operate over expression", ex, ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }
    }

    @Override
    public Expression visitExpressionNumber(DSLversionParser.ExpressionNumberContext ctx) {
        try {
            return new NumericExpression(Double.parseDouble(ctx.NUMBER().getText()));
        } catch (NumberFormatException e) {
            throw new DSLException("Cannot convert to double!", e, ctx.NUMBER().getSymbol().getLine(), ctx.NUMBER().getSymbol().getCharPositionInLine());
        }
    }

    @Override
    public Expression visitExpressionPI(DSLversionParser.ExpressionPIContext ctx) {
        return new NumericExpression(Math.PI);
    }

    @Override
    public Expression visitExpressionColor(DSLversionParser.ExpressionColorContext ctx) {
        try {
            return new ColorExpression(Color.valueOf(ctx.COLOR().getText()));
        } catch (IllegalArgumentException e) {
            throw new DSLException("Unknown color!", e, ctx.COLOR().getSymbol().getLine(), ctx.COLOR().getSymbol().getCharPositionInLine());
        }
    }

    @Override
    public Expression visitExpressionIdentifier(DSLversionParser.ExpressionIdentifierContext ctx) {
        Variable variable = variableMap.get(ctx.IDENTIFIER().getText());
        return switch (variable.type()) {
            case COLOR -> new ColorExpression(((Color) variable));
            case DISTANCE -> {
                Distance distance = ((Distance) variable);
                if (!distance.hasValue()) {
                    throw new DSLException("Null reference!", ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
                }
                yield new NumericExpression(distance.asDouble());
            }
            case POSITION -> {
                Position position = ((Position) variable);
                try {
                    yield new TupleExpression(position);
                } catch (ModelingException e) {
                    throw new DSLException("Null reference!", e, ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
                }
            }
            case VELOCITY -> {
                Velocity velocity = ((Velocity) variable);
                if (!velocity.hasValue()) {
                    throw new DSLException("Null reference!", ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
                }
                yield new NumericExpression(velocity.velocity());
            }
            default -> new VariableExpression(variable);


        };
    }

    @Override
    public Expression visitExpressionTuple(DSLversionParser.ExpressionTupleContext ctx) {
        Expression xExpression = visit(ctx.x);
        Expression yExpression = visit(ctx.y);
        Expression zExpression = visit(ctx.z);

        if (!(xExpression instanceof NumericExpression)) {
            throw new DSLException("Expected numeric expression!", ctx.x.start.getLine(), ctx.x.start.getCharPositionInLine());
        }

        if (!(yExpression instanceof NumericExpression)) {
            throw new DSLException("Expected number expression!", ctx.y.start.getLine(), ctx.y.start.getCharPositionInLine());
        }

        if (!(zExpression instanceof NumericExpression)) {
            throw new DSLException("Expected number expression!", ctx.z.start.getLine(), ctx.z.start.getCharPositionInLine());
        }

        return new TupleExpression(((NumericExpression) xExpression).asDouble(), ((NumericExpression) yExpression).asDouble(), ((NumericExpression) zExpression).asDouble());

    }

    @Override
    public Expression visitExpressionArgument(DSLversionParser.ExpressionArgumentContext ctx) {
//        ConstructorExpression constructorExpression =
        return super.visitExpressionArgument(ctx);
    }
}
