// Generated from C:/Users/gonca/Downloads/sem4pi-2024-2025-sem4pi_2024_2025_g43/sem4pi-2024-2025-sem4pi_2024_2025_g43/docs/Sprint3/LPROG_Gramaticas/DSLversion.g4 by ANTLR 4.13.2
package eapli.shodrone.dsl.autogen.figure;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DSLversionParser}.
 */
public interface DSLversionListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(DSLversionParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(DSLversionParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#header}.
	 * @param ctx the parse tree
	 */
	void enterHeader(DSLversionParser.HeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#header}.
	 * @param ctx the parse tree
	 */
	void exitHeader(DSLversionParser.HeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#actions}.
	 * @param ctx the parse tree
	 */
	void enterActions(DSLversionParser.ActionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#actions}.
	 * @param ctx the parse tree
	 */
	void exitActions(DSLversionParser.ActionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(DSLversionParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(DSLversionParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#simpleAction}.
	 * @param ctx the parse tree
	 */
	void enterSimpleAction(DSLversionParser.SimpleActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#simpleAction}.
	 * @param ctx the parse tree
	 */
	void exitSimpleAction(DSLversionParser.SimpleActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#declarationWithAssignment}.
	 * @param ctx the parse tree
	 */
	void enterDeclarationWithAssignment(DSLversionParser.DeclarationWithAssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#declarationWithAssignment}.
	 * @param ctx the parse tree
	 */
	void exitDeclarationWithAssignment(DSLversionParser.DeclarationWithAssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstructorDeclaration(DSLversionParser.ConstructorDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#constructorDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstructorDeclaration(DSLversionParser.ConstructorDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#assignment}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(DSLversionParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#assignment}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(DSLversionParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#methods}.
	 * @param ctx the parse tree
	 */
	void enterMethods(DSLversionParser.MethodsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#methods}.
	 * @param ctx the parse tree
	 */
	void exitMethods(DSLversionParser.MethodsContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#objectMethod}.
	 * @param ctx the parse tree
	 */
	void enterObjectMethod(DSLversionParser.ObjectMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#objectMethod}.
	 * @param ctx the parse tree
	 */
	void exitObjectMethod(DSLversionParser.ObjectMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#bareMethod}.
	 * @param ctx the parse tree
	 */
	void enterBareMethod(DSLversionParser.BareMethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#bareMethod}.
	 * @param ctx the parse tree
	 */
	void exitBareMethod(DSLversionParser.BareMethodContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void enterAfterBlock(DSLversionParser.AfterBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#afterBlock}.
	 * @param ctx the parse tree
	 */
	void exitAfterBlock(DSLversionParser.AfterBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void enterBeforeBlock(DSLversionParser.BeforeBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#beforeBlock}.
	 * @param ctx the parse tree
	 */
	void exitBeforeBlock(DSLversionParser.BeforeBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void enterGroupBlock(DSLversionParser.GroupBlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#groupBlock}.
	 * @param ctx the parse tree
	 */
	void exitGroupBlock(DSLversionParser.GroupBlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#groups}.
	 * @param ctx the parse tree
	 */
	void enterGroups(DSLversionParser.GroupsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#groups}.
	 * @param ctx the parse tree
	 */
	void exitGroups(DSLversionParser.GroupsContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#statementList}.
	 * @param ctx the parse tree
	 */
	void enterStatementList(DSLversionParser.StatementListContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#statementList}.
	 * @param ctx the parse tree
	 */
	void exitStatementList(DSLversionParser.StatementListContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#pause}.
	 * @param ctx the parse tree
	 */
	void enterPause(DSLversionParser.PauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#pause}.
	 * @param ctx the parse tree
	 */
	void exitPause(DSLversionParser.PauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(DSLversionParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(DSLversionParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code minExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMinExpression(DSLversionParser.MinExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code minExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMinExpression(DSLversionParser.MinExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code nullExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNullExpression(DSLversionParser.NullExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code nullExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNullExpression(DSLversionParser.NullExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code atomic}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterAtomic(DSLversionParser.AtomicContext ctx);
	/**
	 * Exit a parse tree produced by the {@code atomic}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitAtomic(DSLversionParser.AtomicContext ctx);
	/**
	 * Enter a parse tree produced by the {@code incExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterIncExpression(DSLversionParser.IncExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code incExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitIncExpression(DSLversionParser.IncExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code decExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDecExpression(DSLversionParser.DecExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code decExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDecExpression(DSLversionParser.DecExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code multExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterMultExpression(DSLversionParser.MultExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code multExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitMultExpression(DSLversionParser.MultExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code divExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterDivExpression(DSLversionParser.DivExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code divExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitDivExpression(DSLversionParser.DivExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterPlusExpression(DSLversionParser.PlusExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code plusExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitPlusExpression(DSLversionParser.PlusExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code negateExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterNegateExpression(DSLversionParser.NegateExpressionContext ctx);
	/**
	 * Exit a parse tree produced by the {@code negateExpression}
	 * labeled alternative in {@link DSLversionParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitNegateExpression(DSLversionParser.NegateExpressionContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionNumber}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionNumber(DSLversionParser.ExpressionNumberContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionNumber}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionNumber(DSLversionParser.ExpressionNumberContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionPI}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionPI(DSLversionParser.ExpressionPIContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionPI}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionPI(DSLversionParser.ExpressionPIContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionColor}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionColor(DSLversionParser.ExpressionColorContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionColor}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionColor(DSLversionParser.ExpressionColorContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionIdentifier}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionIdentifier(DSLversionParser.ExpressionIdentifierContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionIdentifier}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionIdentifier(DSLversionParser.ExpressionIdentifierContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionTuple}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionTuple(DSLversionParser.ExpressionTupleContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionTuple}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionTuple(DSLversionParser.ExpressionTupleContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionPrimary}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterExpressionPrimary(DSLversionParser.ExpressionPrimaryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionPrimary}
	 * labeled alternative in {@link DSLversionParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitExpressionPrimary(DSLversionParser.ExpressionPrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link DSLversionParser#method}.
	 * @param ctx the parse tree
	 */
	void enterMethod(DSLversionParser.MethodContext ctx);
	/**
	 * Exit a parse tree produced by {@link DSLversionParser#method}.
	 * @param ctx the parse tree
	 */
	void exitMethod(DSLversionParser.MethodContext ctx);
	/**
	 * Enter a parse tree produced by the {@code expressionArgument}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterExpressionArgument(DSLversionParser.ExpressionArgumentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code expressionArgument}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitExpressionArgument(DSLversionParser.ExpressionArgumentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code atomicArgument}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterAtomicArgument(DSLversionParser.AtomicArgumentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code atomicArgument}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitAtomicArgument(DSLversionParser.AtomicArgumentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code noArgs}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterNoArgs(DSLversionParser.NoArgsContext ctx);
	/**
	 * Exit a parse tree produced by the {@code noArgs}
	 * labeled alternative in {@link DSLversionParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitNoArgs(DSLversionParser.NoArgsContext ctx);
}