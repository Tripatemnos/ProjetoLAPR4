// Generated from D:/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g43_v3/shodrone.integrations.plugin.dsl/src/main/antlr/shodrone/Integrations/plugins/dsl/Drone/Drone.g4 by ANTLR 4.13.2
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
	 * Enter a parse tree produced by {@link DroneParser#version_stmt}.
	 * @param ctx the parse tree
	 */
	void enterVersion_stmt(DroneParser.Version_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#version_stmt}.
	 * @param ctx the parse tree
	 */
	void exitVersion_stmt(DroneParser.Version_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#type_section}.
	 * @param ctx the parse tree
	 */
	void enterType_section(DroneParser.Type_sectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#type_section}.
	 * @param ctx the parse tree
	 */
	void exitType_section(DroneParser.Type_sectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#type_description}.
	 * @param ctx the parse tree
	 */
	void enterType_description(DroneParser.Type_descriptionContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#type_description}.
	 * @param ctx the parse tree
	 */
	void exitType_description(DroneParser.Type_descriptionContext ctx);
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
	 * Enter a parse tree produced by {@link DroneParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(DroneParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(DroneParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#declaration_stmt}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration_stmt(DroneParser.Declaration_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#declaration_stmt}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration_stmt(DroneParser.Declaration_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#type_spec}.
	 * @param ctx the parse tree
	 */
	void enterType_spec(DroneParser.Type_specContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#type_spec}.
	 * @param ctx the parse tree
	 */
	void exitType_spec(DroneParser.Type_specContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#command_stmt}.
	 * @param ctx the parse tree
	 */
	void enterCommand_stmt(DroneParser.Command_stmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#command_stmt}.
	 * @param ctx the parse tree
	 */
	void exitCommand_stmt(DroneParser.Command_stmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(DroneParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(DroneParser.ArgumentsContext ctx);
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
	 * Enter a parse tree produced by {@link DroneParser#array_of_positions}.
	 * @param ctx the parse tree
	 */
	void enterArray_of_positions(DroneParser.Array_of_positionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#array_of_positions}.
	 * @param ctx the parse tree
	 */
	void exitArray_of_positions(DroneParser.Array_of_positionsContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#coordinate_literal}.
	 * @param ctx the parse tree
	 */
	void enterCoordinate_literal(DroneParser.Coordinate_literalContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#coordinate_literal}.
	 * @param ctx the parse tree
	 */
	void exitCoordinate_literal(DroneParser.Coordinate_literalContext ctx);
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
	 * Enter a parse tree produced by {@link DroneParser#literal_value}.
	 * @param ctx the parse tree
	 */
	void enterLiteral_value(DroneParser.Literal_valueContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#literal_value}.
	 * @param ctx the parse tree
	 */
	void exitLiteral_value(DroneParser.Literal_valueContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#unit}.
	 * @param ctx the parse tree
	 */
	void enterUnit(DroneParser.UnitContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#unit}.
	 * @param ctx the parse tree
	 */
	void exitUnit(DroneParser.UnitContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#float_val}.
	 * @param ctx the parse tree
	 */
	void enterFloat_val(DroneParser.Float_valContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#float_val}.
	 * @param ctx the parse tree
	 */
	void exitFloat_val(DroneParser.Float_valContext ctx);
	/**
	 * Enter a parse tree produced by {@link DroneParser#int_val}.
	 * @param ctx the parse tree
	 */
	void enterInt_val(DroneParser.Int_valContext ctx);
	/**
	 * Exit a parse tree produced by {@link DroneParser#int_val}.
	 * @param ctx the parse tree
	 */
	void exitInt_val(DroneParser.Int_valContext ctx);
}