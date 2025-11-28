package eapli.shodrone.dsl.lang.figure.concept.expression;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import eapli.shodrone.dsl.lang.figure.ModelingException;
import eapli.shodrone.dsl.lang.figure.concept.Expression;
import eapli.shodrone.dsl.lang.figure.concept.ExpressionType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Position;

@AllArgsConstructor
@NoArgsConstructor
public class TupleExpression implements Expression {

    private double x;
    private double y;
    private double z;

    public Position asPosition(String name) {
        return new Position(name, x, y, z);
    }

    public TupleExpression(Position position) throws ModelingException {
        if (!position.hasValue()) {
            throw new ModelingException("Tuple is not yet assigned a value!");
        }
        this.x = position.getX();
        this.y = position.getY();
        this.z = position.getZ();
    }


    @Override
    public ExpressionType resultType() {
        return ExpressionType.TUPLE;
    }

    @Override
    public Object result() {
        return new Position("anonymous", x, y, z);
    }

    @Override
    public Expression addition(Expression e) throws ModelingException {
        if (!(e instanceof TupleExpression)) {
            Expression.throwModelingException("sum", resultType(), e.resultType());
        }
        TupleExpression other = (TupleExpression) e;
        return new TupleExpression(x + other.x, y + other.y, z + other.z);
    }

    @Override
    public Expression subtraction(Expression e) throws ModelingException {
        if (!(e instanceof TupleExpression)) {
            Expression.throwModelingException("subtraction", resultType(), e.resultType());
        }
        TupleExpression other = (TupleExpression) e;
        return new TupleExpression(x - other.x, y - other.y, z - other.z);
    }

    @Override
    public Expression multiplication(Expression e) throws ModelingException {
        if (!(e instanceof TupleExpression)) {
            Expression.throwModelingException("multiplication", resultType(), e.resultType());
        }
        TupleExpression other = (TupleExpression) e;
        return new TupleExpression(y * other.z - z * other.y, z * other.x - x * other.z, x * other.y - y * other.x);
    }

    @Override
    public Expression division(Expression e) throws ModelingException {
        if (!(e instanceof TupleExpression)) {
            Expression.throwModelingException("division", resultType(), e.resultType());
        }
        throw new ModelingException("Cannot divide two vectors!");
    }

    @Override
    public Expression plus() throws ModelingException {
        return new TupleExpression(x, y, z);
    }

    @Override
    public Expression minus() throws ModelingException {
        return new TupleExpression(-x, -y, -z);
    }

    @Override
    public Expression inc() throws ModelingException {
        return new TupleExpression(x + 1, y + 1, z + 1);
    }

    @Override
    public Expression dec() throws ModelingException {
        return new TupleExpression(-x, -y, -z);
    }
}
