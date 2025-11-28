package eapli.shodrone.dsl.lang.figure.concept.expression;

import lombok.AllArgsConstructor;
import eapli.shodrone.dsl.lang.figure.ModelingException;
import eapli.shodrone.dsl.lang.figure.concept.Expression;
import eapli.shodrone.dsl.lang.figure.concept.ExpressionType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Color;

@AllArgsConstructor
public class ColorExpression implements Expression {

    private Color color;

    @Override
    public ExpressionType resultType() {
        return ExpressionType.COLOR;
    }

    @Override
    public Color result() {
        return color;
    }

    @Override
    public Expression addition(Expression e) throws ModelingException {
        if (!(e instanceof ColorExpression)) {
            Expression.throwModelingException("sum", ExpressionType.COLOR, e.resultType());
        }

        return new ColorExpression(color.add(((ColorExpression) e).color));
    }

    @Override
    public Expression subtraction(Expression e) throws ModelingException {
        if (!(e instanceof ColorExpression)) {
            Expression.throwModelingException("subtraction", ExpressionType.COLOR, e.resultType());
        }

        return new ColorExpression(color.subtract(((ColorExpression) e).color));
    }

    @Override
    public Expression multiplication(Expression e) throws ModelingException {
        if (!(e instanceof ColorExpression)) {
            Expression.throwModelingException("multiplication", ExpressionType.COLOR, e.resultType());
        }

        return new ColorExpression(color.multiply(((ColorExpression) e).color));
    }

    @Override
    public Expression division(Expression e) throws ModelingException {
        if (!(e instanceof ColorExpression)) {
            Expression.throwModelingException("division", ExpressionType.COLOR, e.resultType());
        }

        return new ColorExpression(color.divide(((ColorExpression) e).color));
    }

    @Override
    public Expression plus() throws ModelingException {
        return new ColorExpression(color);
    }

    @Override
    public Expression minus() throws ModelingException {
        return new ColorExpression(color.negate());
    }

    @Override
    public Expression inc() throws ModelingException {
        return new ColorExpression(color.inc());
    }

    @Override
    public Expression dec() throws ModelingException {
        return new ColorExpression(color.dec());
    }
}
