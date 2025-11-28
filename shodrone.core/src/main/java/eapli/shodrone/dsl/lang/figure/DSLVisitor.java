package eapli.shodrone.dsl.lang.figure;

import eapli.shodrone.dsl.autogen.figure.DSLversionBaseVisitor;
import eapli.shodrone.dsl.autogen.figure.DSLversionParser;
import eapli.shodrone.dsl.lang.figure.concept.*;
import eapli.shodrone.dsl.lang.figure.concept.expression.*;
import eapli.shodrone.dsl.lang.figure.concept.method.*;
import eapli.shodrone.dsl.lang.figure.concept.group.AfterGroup;
import eapli.shodrone.dsl.lang.figure.concept.group.BeforeGroup;
import eapli.shodrone.dsl.lang.figure.concept.group.FreeGroup;
import eapli.shodrone.dsl.lang.figure.concept.group.GenericGroup;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Distance;
import eapli.shodrone.dsl.lang.figure.concept.primitive.DroneType;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Position;
import eapli.shodrone.dsl.lang.figure.concept.primitive.Velocity;
import eapli.shodrone.dsl.lang.figure.concept.shape.Circle;
import eapli.shodrone.dsl.lang.figure.concept.shape.Circumference;
import eapli.shodrone.dsl.lang.figure.concept.shape.Line;
import eapli.shodrone.dsl.lang.figure.concept.shape.Rectangle;

import java.util.*;

public class DSLVisitor extends DSLversionBaseVisitor<Object> {

    private final static String SUPPORTED_VERSION = "1.1.23";
    private final Map<String, Variable> variables = new LinkedHashMap<>();
    private final List<Group> groups = new LinkedList<>();
    private long startTime;
    private long endTime;
    private GenericGroup currentGroup = new FreeGroup();
    private BeforeGroup beforeGroup = null;
    private AfterGroup afterGroup = null;


    @Override
    public Object visitProgram(DSLversionParser.ProgramContext ctx) {
        startTime = System.currentTimeMillis();
        Object obj = super.visitProgram(ctx);
        endTime = System.currentTimeMillis();
        return obj;

    }

    @Override
    public Object visitHeader(DSLversionParser.HeaderContext ctx) {
        String version = ctx.VERSION_NUMBER().getText();
        if (!version.equals(SUPPORTED_VERSION)) {
            throw new DSLException("Unsupported version. Expected \"%s\" but got \"%s\"!", ctx.VERSION_NUMBER().getSymbol().getLine(), ctx.VERSION_NUMBER().getSymbol().getStartIndex());
        }
        return super.visitHeader(ctx);
    }

    @Override
    public Object visitSimpleAction(DSLversionParser.SimpleActionContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        switch (ctx.type().getText()) {
            case "DroneType" -> variables.put(name, new DroneType(name));
            case "Position" -> variables.put(name, new Position(name));
            case "Velocity" -> variables.put(name, new Velocity(name));
            case "Distance" -> variables.put(name, new Distance(name));
            case "Line" -> variables.put(name, new Line(name));
            case "Rectangle" -> variables.put(name, new Rectangle(name));
            case "Circle" -> variables.put(name, new Circle(name));
            case "Circumference" -> variables.put(name, new Circumference(name));
            default ->
                    throw new DSLException("Unsupported variable type!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
        }

        return super.visitSimpleAction(ctx);
    }

    @Override
    public Object visitExpressionArgument(DSLversionParser.ExpressionArgumentContext ctx) {
        ExpressionVisitor visitor = new ExpressionVisitor(variables);
        List<Expression> args = new ArrayList<>();
        Expression expression = visitor.visit(ctx.expression());
        Object o = visit(ctx.arguments());
        if (o instanceof ConstructorExpression constructorExpression) {
            args.add(expression);
            args.addAll(List.of(constructorExpression.getArguments()));
            return new ConstructorExpression(args.toArray(new Expression[0]));
        }
        throw new DSLException("Non argument passed in constructor!", ctx.arguments().start.getLine(), ctx.arguments().start.getCharPositionInLine());
    }

    @Override
    public Object visitAtomicArgument(DSLversionParser.AtomicArgumentContext ctx) {
        ExpressionVisitor visitor = new ExpressionVisitor(variables);
        Expression expression = visitor.visit(ctx.expression());
        return new ConstructorExpression(new Expression[]{expression});
    }

    @Override
    public Object visitNoArgs(DSLversionParser.NoArgsContext ctx) {
        return new ConstructorExpression(new Expression[0]);
    }

    @Override
    public Object visitConstructorDeclaration(DSLversionParser.ConstructorDeclarationContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        String type = ctx.type().getText();
        Object object = visit(ctx.arguments());
        if (!(object instanceof ConstructorExpression)) {
            throw new DSLException("Not a valid argument declaration!", ctx.arguments().start.getLine(), ctx.arguments().start.getCharPositionInLine());
        }

        ConstructorExpression constructorExpression = (ConstructorExpression) object;


        switch (type) {
            case "Line" -> {
                Object[] args = constructorExpression.getArguments();
                if (args.length != 3)
                    throw new DSLException("Expected 3 arguments but got " + args.length + "!", ctx.arguments().stop.getLine(), ctx.arguments().stop.getCharPositionInLine());
                TupleExpression origin = null;
                try {
                    origin = ((TupleExpression) args[0]);
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.POSITION, ((Expression) args[0]).resultType()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                NumericExpression length = null;
                try {
                    length = ((NumericExpression) args[1]);
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DISTANCE, ((Expression) args[1]).resultType()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                VariableExpression droneType = null;
                try {
                    droneType = ((VariableExpression) args[2]);
                    if (droneType.getVariable().type() != VariableType.DRONE_TYPE) {
                        throw new ClassCastException(String.format("Invalid type! Expected \"%s\"", VariableType.DRONE_TYPE));
                    }
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DRONE_TYPE, ((Expression) args[0]).resultType()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                variables.put(name, new Line(name, origin.asPosition("anonymous"), length.asDistance("anonymous"), ((DroneType) droneType.getVariable())));
            }
            case "Rectangle" -> {
                Object[] args = constructorExpression.getArguments();
                if (args.length != 4)
                    throw new DSLException("Expected 3 arguments but got " + args.length + "!", ctx.arguments().stop.getLine(), ctx.arguments().stop.getCharPositionInLine());
                Position origin = null;
                try {
                    origin = ((TupleExpression) args[0]).asPosition("anonymous");
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.POSITION, ((Variable) args[0]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                Distance width = null;
                try {
                    width = ((NumericExpression) args[1]).asDistance("anonymous");
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DISTANCE, ((Variable) args[1]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                Distance height = null;
                try {
                    height = ((NumericExpression) args[2]).asDistance("anonymous");
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DISTANCE, ((Variable) args[1]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                DroneType droneType = null;
                try {
                    VariableExpression varExpress = ((VariableExpression) args[3]);
                    if (varExpress.getVariable().type() != VariableType.DRONE_TYPE) {
                        throw new ClassCastException("Invalid type!");
                    }
                    droneType = ((DroneType) varExpress.getVariable());
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DRONE_TYPE, ((Variable) args[0]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                variables.put(name, new Rectangle(name, origin, width, height, droneType));
            }
            case "Circle" -> {
                Object[] args = constructorExpression.getArguments();
                if (args.length != 3)
                    throw new DSLException("Expected 3 arguments but got " + args.length + "!", ctx.arguments().stop.getLine(), ctx.arguments().stop.getCharPositionInLine());
                Position origin = null;
                try {
                    origin = ((TupleExpression) args[0]).asPosition("anonymous");
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.POSITION, ((Variable) args[0]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                Distance radius = null;
                try {
                    radius = ((NumericExpression) args[1]).asDistance("anonymous");
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DISTANCE, ((Variable) args[1]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                DroneType droneType = null;
                try {
                    VariableExpression varExpress = ((VariableExpression) args[2]);
                    if (!(varExpress.getVariable() instanceof DroneType)) {
                        throw new ClassCastException("Invalid Type!");
                    }
                    droneType = ((DroneType) varExpress.getVariable());
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DRONE_TYPE, ((Variable) args[0]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                variables.put(name, new Circle(name, origin, radius, droneType));
            }
            case "Circumference" -> {
                Object[] args = constructorExpression.getArguments();
                if (args.length != 3)
                    throw new DSLException("Expected 3 arguments but got " + args.length + "!", ctx.arguments().stop.getLine(), ctx.arguments().stop.getCharPositionInLine());
                Position origin = null;
                try {
                    origin = ((TupleExpression) args[0]).asPosition("anonymous");
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.POSITION, ((Variable) args[0]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                Distance radius = null;
                try {
                    radius = ((NumericExpression) args[1]).asDistance("anonymous");
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DISTANCE, ((Variable) args[1]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                DroneType droneType = null;
                try {
                    VariableExpression varExpress = ((VariableExpression) args[2]);
                    if (!(varExpress.getVariable() instanceof DroneType)) {
                        throw new ClassCastException("Invalid Type!");
                    }
                    droneType = ((DroneType) varExpress.getVariable());
                } catch (ClassCastException e) {
                    throw new DSLException(String.format("Invalid type! Expected \"%s\" but got \"%s\"", VariableType.DRONE_TYPE, ((Variable) args[0]).type()), e,
                            ctx.arguments().start.getLine(),
                            ctx.arguments().start.getCharPositionInLine());
                }
                variables.put(name, new Circumference(name, origin, radius, droneType));
            }
            default ->
                    throw new DSLException("Unsupported constructor type!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
        }

        // Store the context for later evaluation if needed
        // For now, we'll handle this in a second pass or when the constructor is actually used
        return null;
    }

    @Override
    public Object visitDeclarationWithAssignment(DSLversionParser.DeclarationWithAssignmentContext ctx) {
        // First create the variable
        String name = ctx.IDENTIFIER().getText();
        ExpressionVisitor expressionVisitor = new ExpressionVisitor(variables);
        Expression expression = expressionVisitor.visit(ctx.expression());
        switch (ctx.type().getText()) {
            case "DroneType" ->
                    throw new DSLException("DroneType cannot be assigned!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
            case "Position" -> {
                if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() == VariableType.POSITION) {
                    variables.put(name, varExpress.getVariable());
                } else if (expression instanceof TupleExpression tuple) {
                    Position pos = tuple.asPosition(name);
                    variables.put(name, new Position(name, pos.getX(), pos.getY(), pos.getZ()));
                } else {
                    throw new DSLException("Expected a position!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
                }
            }
            case "Velocity" -> {
                if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() == VariableType.VELOCITY) {
                    variables.put(name, varExpress.getVariable());
                } else if (expression instanceof NumericExpression number) {
                    variables.put(name, new Velocity(name, number.asDouble()));
                } else {
                    throw new DSLException("Expected a velocity!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
                }
            }
            case "Distance" -> {
                if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() == VariableType.DISTANCE) {
                    variables.put(name, varExpress.getVariable());
                } else if (expression instanceof NumericExpression number) {
                    variables.put(name, new Distance(name, number.asDouble()));
                } else {
                    throw new DSLException("Expected a distance!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
                }
            }
            case "Line" -> {
                if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() == VariableType.LINE) {
                    variables.put(name, varExpress.getVariable());
                } else {
                    throw new DSLException("Expected a line!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
                }
            }
            case "Rectangle" -> {
                if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() == VariableType.RECTANGLE) {
                    variables.put(name, varExpress.getVariable());
                } else {
                    throw new DSLException("Expected a line!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
                }
            }
            case "Circle" -> {
                if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() == VariableType.CIRCLE) {
                    variables.put(name, varExpress.getVariable());
                } else {
                    throw new DSLException("Expected a line!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
                }
            }
            case "Circumference" -> {
                if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() == VariableType.CIRCUMFERENCE) {
                    variables.put(name, varExpress.getVariable());
                } else {
                    throw new DSLException("Expected a line!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
                }
            }
            default ->
                    throw new DSLException("Unsupported variable type!", ctx.type().getStart().getLine(), ctx.type().getStart().getCharPositionInLine());
        }
        return null;

    }


    @Override
    public Object visitAssignment(DSLversionParser.AssignmentContext ctx) {
        String name = ctx.IDENTIFIER().getText();
        if (!variables.containsKey(name)) {
            throw new DSLException("undefined reference!", ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
        }
        ExpressionVisitor visitor = new ExpressionVisitor(variables);
        Expression expression = visitor.visit(ctx.expression());
        Variable variable = variables.get(name);
        if (variable.type() == VariableType.DRONE_TYPE) {
            throw new DSLException("Cannot assign value to DroneType!", ctx.expression().getStart().getLine(), ctx.expression().getStart().getCharPositionInLine());
        }

        if (expression instanceof VariableExpression varExpress && varExpress.getVariable().type() != variable.type()) {
            throw new DSLException("Incompatible types!", ctx.expression().getStart().getLine(), ctx.expression().getStart().getCharPositionInLine());
        }

        switch (variable.type()) {
            case VELOCITY -> {
                if (expression instanceof NumericExpression numericExpression) {
                    variables.put(name, new Velocity(name, numericExpression.asDouble()));
                }
                throw new DSLException("Incompatible assigned type!", ctx.expression().getStart().getLine(), ctx.expression().getStart().getCharPositionInLine());
            }
            case POSITION -> {
                if (expression instanceof TupleExpression numericExpression) {
                    Position pos = numericExpression.asPosition(name);
                    variables.put(name, new Position(name, pos.getX(), pos.getY(), pos.getZ()));
                }
                throw new DSLException("Incompatible assigned type!", ctx.expression().getStart().getLine(), ctx.expression().getStart().getCharPositionInLine());
            }
            case DISTANCE -> {
                if (expression instanceof NumericExpression numericExpression) {
                    variables.put(name, new Velocity(name, numericExpression.asDouble()));
                }
                throw new DSLException("Incompatible assigned type!", ctx.expression().getStart().getLine(), ctx.expression().getStart().getCharPositionInLine());
            }
            default ->
                    throw new DSLException("Incompatible Types!", ctx.expression().getStart().getLine(), ctx.expression().getStart().getCharPositionInLine());
        }

    }

    @Override
    public Object visitPause(DSLversionParser.PauseContext ctx) {

        ExpressionVisitor visitor = new ExpressionVisitor(variables);
        Expression expression = visitor.visit(ctx.expression());
        if (!(expression instanceof NumericExpression numericExpression)) {
            throw new DSLException("Expected numeric expression!", ctx.expression().getStart().getLine(), ctx.expression().getStart().getCharPositionInLine());
        }

        for (Variable variable : variables.values()) {
            this.currentGroup.addMethod(variable, new PauseMethod(numericExpression.asDouble()));
        }
        return null;
    }


    @Override
    public Object visitAfterBlock(DSLversionParser.AfterBlockContext ctx) {
        this.afterGroup = new AfterGroup();
        visitChildren(ctx);
        this.groups.add(afterGroup);
        this.afterGroup = null;
        return null;
    }

    @Override
    public Object visitBeforeBlock(DSLversionParser.BeforeBlockContext ctx) {
        this.beforeGroup = new BeforeGroup();
        visitChildren(ctx);
        this.groups.add(beforeGroup);
        this.beforeGroup = null;
        return null;
    }


    @Override
    public Object visitGroupBlock(DSLversionParser.GroupBlockContext ctx) {
        if (this.currentGroup != null) {
            if (!(this.currentGroup instanceof FreeGroup)) {
                throw new DSLException("Cannot support nested generic groups!", ctx.start.getLine(), ctx.start.getCharPositionInLine());
            }
            flushCurrentGroup();
        }
        this.currentGroup = new GenericGroup();
        visit(ctx.statementList());
        flushCurrentGroup();
        return null;
    }

    @Override
    public Object visitMethods(DSLversionParser.MethodsContext ctx) {
        if (this.currentGroup == null) {
            this.currentGroup = new FreeGroup();
        }
        return visitChildren(ctx);
    }

    @Override
    public Object visitBareMethod(DSLversionParser.BareMethodContext ctx) {

        String name = ctx.IDENTIFIER().getText();
        if (!variables.containsKey(name)) {
            throw new DSLException("Undefined reference!", ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
        }

        Variable variable = variables.get(name);

        if (!(variable instanceof Shape)) {
            throw new DSLException("Not instance of shape!", ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }

        if (!variable.hasValue()) {
            throw new DSLException("NNull reference!", ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
        }


        this.currentGroup.addMethod(variable, new LightsOffMethod());


        return null;
    }

    @Override
    public Object visitObjectMethod(DSLversionParser.ObjectMethodContext ctx) {

        String name = ctx.IDENTIFIER().getText();
        if (!variables.containsKey(name)) {
            throw new DSLException("Undefined reference!", ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
        }

        Variable variable = variables.get(name);

        if (!(variable instanceof Shape)) {
            throw new DSLException("Not instance of shape!", ctx.start.getLine(), ctx.start.getCharPositionInLine());
        }

        if (!variable.hasValue()) {
            throw new DSLException("NNull reference!", ctx.IDENTIFIER().getSymbol().getLine(), ctx.IDENTIFIER().getSymbol().getCharPositionInLine());
        }


        Expression expression = ((Expression) visit(ctx.arguments()));
        switch (ctx.method().getText()) {
            case "lightsOn" -> {
                if (!(expression instanceof ConstructorExpression constructorExpression)) {
                    throw new DSLException("Expected Constructor Expression!", ctx.arguments().start.getLine(), ctx.arguments().start.getCharPositionInLine());
                }
                this.currentGroup.addMethod(variable, new LightsOnMethod(((ColorExpression) constructorExpression.getArguments()[0]).result()));
            }
            case "move" -> {
                if (!(expression instanceof ConstructorExpression constructorExpression)) {
                    throw new DSLException("Expected move arguments!", ctx.arguments().start.getLine(), ctx.arguments().start.getCharPositionInLine());
                }

                Expression[] arguments = constructorExpression.getArguments();

                if (arguments.length != 3) {
                    throw new DSLException("Expected 3 arguments but got " + arguments.length,
                            ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                }

                Position vector = ensurePosition(arguments[0], ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                Distance dist = ensureDistance(arguments[1], ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                Velocity vel = ensureVelocity(arguments[2], ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                this.currentGroup.addMethod(variable, new MoveMethod(vector, dist, vel));
            }
            case "rotate" -> {
                if (!(expression instanceof ConstructorExpression constructorExpression)) {
                    throw new DSLException("Expected move arguments!", ctx.arguments().start.getLine(), ctx.arguments().start.getCharPositionInLine());
                }

                Expression[] arguments = constructorExpression.getArguments();

                if (arguments.length != 4) {
                    throw new DSLException("Expected 4 arguments but got " + arguments.length,
                            ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                }

                Position reference = ensurePosition(arguments[0], ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                Position referenceAxis = ensurePosition(arguments[1], ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                Distance angle = ensureDistance(arguments[2], ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                Velocity angVel = ensureVelocity(arguments[2], ctx.LPAREN().getSymbol().getLine(), ctx.LPAREN().getSymbol().getCharPositionInLine());
                this.currentGroup.addMethod(variable, new RotateMethod(reference, referenceAxis, angle, angVel));
            }
        }


        return super.visitObjectMethod(ctx);
    }

    private Velocity ensureVelocity(Expression expression, int line, int charPositionInLine) {
        if (expression instanceof VariableExpression variableExpression) {
            if (!variableExpression.getVariable().hasValue()) {
                throw new DSLException("Null reference!", line, charPositionInLine);
            }
            if (variableExpression.getVariable().type() != VariableType.VELOCITY) {
                throw new DSLException("Invalid type!", line, charPositionInLine);
            }

            return ((Velocity) variableExpression.getVariable());
        } else if (expression instanceof NumericExpression tupleExpression) {
            return tupleExpression.asVelocity("anonymous");
        }
        throw new DSLException("Either invalid or unsupported type!", line, charPositionInLine);
    }

    private Distance ensureDistance(Expression expression, int line, int charPositionInLine) {
        if (expression instanceof VariableExpression variableExpression) {
            if (!variableExpression.getVariable().hasValue()) {
                throw new DSLException("Null reference!", line, charPositionInLine);
            }
            if (variableExpression.getVariable().type() != VariableType.DISTANCE) {
                throw new DSLException("Invalid type!", line, charPositionInLine);
            }

            return ((Distance) variableExpression.getVariable());
        } else if (expression instanceof NumericExpression tupleExpression) {
            return tupleExpression.asDistance("anonymous");
        }
        throw new DSLException("Either invalid or unsupported type!", line, charPositionInLine);
    }

    private Position ensurePosition(Expression expression, int line, int charPositionInLine) {
        if (expression instanceof VariableExpression variableExpression) {
            if (!variableExpression.getVariable().hasValue()) {
                throw new DSLException("Null reference!", line, charPositionInLine);
            }
            if (variableExpression.getVariable().type() != VariableType.POSITION) {
                throw new DSLException("Invalid type!", line, charPositionInLine);
            }

            return ((Position) variableExpression.getVariable());
        } else if (expression instanceof TupleExpression tupleExpression) {
            return tupleExpression.asPosition("anonymous");
        }
        throw new DSLException("Either invalid or unsupported type!", line, charPositionInLine);
    }

    private void flushCurrentGroup() {
        if (this.afterGroup != null) {
            this.afterGroup.nextGroup(this.currentGroup);
            this.currentGroup = null;
            return;
        }
        if (this.beforeGroup != null) {
            this.beforeGroup.nextGroup(this.currentGroup);
            this.currentGroup = null;
            return;
        }
        this.groups.add(this.currentGroup);
        this.currentGroup = null;
    }

    public int droneCount() {
        int count = 0;
        for (Variable value : variables.values()) {
            if (value instanceof Shape shape) {
                count += shape.droneCount();
            }
        }
        return count;
    }

    public void metrics() {
        System.out.println("»Pre-Compilation Results«");
        System.out.println();
        System.out.println("Version: " + SUPPORTED_VERSION);
        System.out.println();
        System.out.println("Variables: " + variables.size());
        for (Variable value : variables.values()) {
            System.out.printf("Name: %s || Type: %s || HasValue: %s || Is Shape? %s%n", value.name(), value.type(), value.hasValue(), "" + (value instanceof Shape));
            System.out.println("Debug Print: " + value);
            System.out.println();
        }
        System.out.println();
        System.out.println("Groups:");

        for (Group group : this.groups) {
            if (group.isEmpty()){
                continue;
            }
            System.out.println(group.debugString());
            System.out.println();
        }

        System.out.println();
        System.out.println("Necessary Drone Count: " + droneCount());
        System.out.println();
        System.out.printf("Pre-Compilation Time: %d ms%n", endTime - startTime);
    }


}