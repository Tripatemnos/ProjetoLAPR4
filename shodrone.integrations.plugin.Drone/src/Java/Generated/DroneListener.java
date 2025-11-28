// Generated from D:/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g43_v3/shodrone.integrations.plugin.Drone/src/Grammar/Drone.g4 by ANTLR 4.13.2
package Generated;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link DroneParser}.
 */
public interface DroneListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link DroneParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(DroneParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(DroneParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#versionHeader}.
	 * @param ctx the parse tree
	 */
	void enterVersionHeader(DroneParser.VersionHeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#versionHeader}.
	 * @param ctx the parse tree
	 */
	void exitVersionHeader(DroneParser.VersionHeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void enterVersionNumber(DroneParser.VersionNumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#versionNumber}.
	 * @param ctx the parse tree
	 */
	void exitVersionNumber(DroneParser.VersionNumberContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#typeDescription}.
	 * @param ctx the parse tree
	 */
	void enterTypeDescription(DroneParser.TypeDescriptionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#typeDescription}.
	 * @param ctx the parse tree
	 */
	void exitTypeDescription(DroneParser.TypeDescriptionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#description}.
	 * @param ctx the parse tree
	 */
	void enterDescription(DroneParser.DescriptionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#description}.
	 * @param ctx the parse tree
	 */
	void exitDescription(DroneParser.DescriptionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(DroneParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(DroneParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#instruction}.
	 * @param ctx the parse tree
	 */
	void enterInstruction(DroneParser.InstructionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#instruction}.
	 * @param ctx the parse tree
	 */
	void exitInstruction(DroneParser.InstructionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(DroneParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(DroneParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#arithmetic}.
	 * @param ctx the parse tree
	 */
	void enterArithmetic(DroneParser.ArithmeticContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#arithmetic}.
	 * @param ctx the parse tree
	 */
	void exitArithmetic(DroneParser.ArithmeticContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(DroneParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(DroneParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFactor(DroneParser.FactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFactor(DroneParser.FactorContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#point}.
	 * @param ctx the parse tree
	 */
	void enterPoint(DroneParser.PointContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#point}.
	 * @param ctx the parse tree
	 */
	void exitPoint(DroneParser.PointContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#arrayOfPoints}.
	 * @param ctx the parse tree
	 */
	void enterArrayOfPoints(DroneParser.ArrayOfPointsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#arrayOfPoints}.
	 * @param ctx the parse tree
	 */
	void exitArrayOfPoints(DroneParser.ArrayOfPointsContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#number}.
	 * @param ctx the parse tree
	 */
	void enterNumber(DroneParser.NumberContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#number}.
	 * @param ctx the parse tree
	 */
	void exitNumber(DroneParser.NumberContext ctx);
}