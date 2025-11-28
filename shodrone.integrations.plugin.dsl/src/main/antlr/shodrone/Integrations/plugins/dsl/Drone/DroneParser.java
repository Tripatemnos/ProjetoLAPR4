// Generated from D:/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g43_v3/shodrone.integrations.plugin.dsl/src/main/antlr/shodrone/Integrations/plugins/dsl/Drone/Drone.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class DroneParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, ID=15, INT=16, DOT=17, 
		ASSIGN=18, SEMI=19, COMMA=20, LPAREN=21, RPAREN=22, LBRACE=23, RBRACE=24, 
		DESCRIPTION_TEXT=25, OPERATOR=26, WS=27;
	public static final int
		RULE_program = 0, RULE_version_stmt = 1, RULE_type_section = 2, RULE_type_description = 3, 
		RULE_description = 4, RULE_statement = 5, RULE_declaration_stmt = 6, RULE_type_spec = 7, 
		RULE_command_stmt = 8, RULE_arguments = 9, RULE_expression = 10, RULE_array_of_positions = 11, 
		RULE_coordinate_literal = 12, RULE_term = 13, RULE_literal_value = 14, 
		RULE_unit = 15, RULE_float_val = 16, RULE_int_val = 17;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "version_stmt", "type_section", "type_description", "description", 
			"statement", "declaration_stmt", "type_spec", "command_stmt", "arguments", 
			"expression", "array_of_positions", "coordinate_literal", "term", "literal_value", 
			"unit", "float_val", "int_val"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'DroneOne programming language version'", "'Types'", "'-'", "'Position'", 
			"'Vector'", "'LinearVelocity'", "'AngularVelocity'", "'Distance'", "'Time'", 
			"'PI'", "'m'", "'ms'", "'rad/s'", "'m/s'", null, null, "'.'", "'='", 
			"';'", "','", "'('", "')'", "'{'", "'}'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, "ID", "INT", "DOT", "ASSIGN", "SEMI", "COMMA", "LPAREN", 
			"RPAREN", "LBRACE", "RBRACE", "DESCRIPTION_TEXT", "OPERATOR", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Drone.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public DroneParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public Version_stmtContext version_stmt() {
			return getRuleContext(Version_stmtContext.class,0);
		}
		public Type_sectionContext type_section() {
			return getRuleContext(Type_sectionContext.class,0);
		}
		public TerminalNode LBRACE() { return getToken(DroneParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(DroneParser.RBRACE, 0); }
		public TerminalNode EOF() { return getToken(DroneParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			version_stmt();
			setState(37);
			type_section();
			setState(38);
			match(LBRACE);
			setState(42);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 33776L) != 0)) {
				{
				{
				setState(39);
				statement();
				}
				}
				setState(44);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(45);
			match(RBRACE);
			setState(46);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Version_stmtContext extends ParserRuleContext {
		public Float_valContext float_val() {
			return getRuleContext(Float_valContext.class,0);
		}
		public Version_stmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_version_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterVersion_stmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitVersion_stmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitVersion_stmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Version_stmtContext version_stmt() throws RecognitionException {
		Version_stmtContext _localctx = new Version_stmtContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_version_stmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(48);
			match(T__0);
			setState(49);
			float_val();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_sectionContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(DroneParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(DroneParser.RBRACE, 0); }
		public List<Type_descriptionContext> type_description() {
			return getRuleContexts(Type_descriptionContext.class);
		}
		public Type_descriptionContext type_description(int i) {
			return getRuleContext(Type_descriptionContext.class,i);
		}
		public Type_sectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_section; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterType_section(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitType_section(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitType_section(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_sectionContext type_section() throws RecognitionException {
		Type_sectionContext _localctx = new Type_sectionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_type_section);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(51);
			match(T__1);
			setState(52);
			match(LBRACE);
			setState(56);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1008L) != 0)) {
				{
				{
				setState(53);
				type_description();
				}
				}
				setState(58);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(59);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_descriptionContext extends ParserRuleContext {
		public Type_specContext type_spec() {
			return getRuleContext(Type_specContext.class,0);
		}
		public DescriptionContext description() {
			return getRuleContext(DescriptionContext.class,0);
		}
		public Type_descriptionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_description; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterType_description(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitType_description(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitType_description(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_descriptionContext type_description() throws RecognitionException {
		Type_descriptionContext _localctx = new Type_descriptionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_type_description);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(61);
			type_spec();
			setState(62);
			match(T__2);
			setState(63);
			description();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DescriptionContext extends ParserRuleContext {
		public TerminalNode DESCRIPTION_TEXT() { return getToken(DroneParser.DESCRIPTION_TEXT, 0); }
		public DescriptionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_description; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterDescription(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitDescription(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitDescription(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DescriptionContext description() throws RecognitionException {
		DescriptionContext _localctx = new DescriptionContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_description);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(65);
			match(DESCRIPTION_TEXT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public Declaration_stmtContext declaration_stmt() {
			return getRuleContext(Declaration_stmtContext.class,0);
		}
		public Command_stmtContext command_stmt() {
			return getRuleContext(Command_stmtContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_statement);
		try {
			setState(69);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__3:
			case T__4:
			case T__5:
			case T__6:
			case T__7:
			case T__8:
				enterOuterAlt(_localctx, 1);
				{
				setState(67);
				declaration_stmt();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(68);
				command_stmt();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Declaration_stmtContext extends ParserRuleContext {
		public Type_specContext type_spec() {
			return getRuleContext(Type_specContext.class,0);
		}
		public TerminalNode ID() { return getToken(DroneParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(DroneParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(DroneParser.SEMI, 0); }
		public Declaration_stmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declaration_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterDeclaration_stmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitDeclaration_stmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitDeclaration_stmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Declaration_stmtContext declaration_stmt() throws RecognitionException {
		Declaration_stmtContext _localctx = new Declaration_stmtContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_declaration_stmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(71);
			type_spec();
			setState(72);
			match(ID);
			setState(73);
			match(ASSIGN);
			setState(74);
			expression(0);
			setState(75);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_specContext extends ParserRuleContext {
		public Type_specContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterType_spec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitType_spec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitType_spec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_specContext type_spec() throws RecognitionException {
		Type_specContext _localctx = new Type_specContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_type_spec);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(77);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1008L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Command_stmtContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(DroneParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(DroneParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(DroneParser.RPAREN, 0); }
		public TerminalNode SEMI() { return getToken(DroneParser.SEMI, 0); }
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public Command_stmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_command_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterCommand_stmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitCommand_stmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitCommand_stmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Command_stmtContext command_stmt() throws RecognitionException {
		Command_stmtContext _localctx = new Command_stmtContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_command_stmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(79);
			match(ID);
			setState(80);
			match(LPAREN);
			setState(82);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2327552L) != 0)) {
				{
				setState(81);
				arguments();
				}
			}

			setState(84);
			match(RPAREN);
			setState(85);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(DroneParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(DroneParser.COMMA, i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterArguments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitArguments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitArguments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_arguments);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(87);
			expression(0);
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(88);
				match(COMMA);
				setState(89);
				expression(0);
				}
				}
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public Token op;
		public Literal_valueContext literal_value() {
			return getRuleContext(Literal_valueContext.class,0);
		}
		public TerminalNode ID() { return getToken(DroneParser.ID, 0); }
		public Coordinate_literalContext coordinate_literal() {
			return getRuleContext(Coordinate_literalContext.class,0);
		}
		public Array_of_positionsContext array_of_positions() {
			return getRuleContext(Array_of_positionsContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(DroneParser.LPAREN, 0); }
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(DroneParser.RPAREN, 0); }
		public TerminalNode OPERATOR() { return getToken(DroneParser.OPERATOR, 0); }
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 20;
		enterRecursionRule(_localctx, 20, RULE_expression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(104);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
			case 1:
				{
				setState(96);
				literal_value();
				}
				break;
			case 2:
				{
				setState(97);
				match(ID);
				}
				break;
			case 3:
				{
				setState(98);
				coordinate_literal();
				}
				break;
			case 4:
				{
				setState(99);
				array_of_positions();
				}
				break;
			case 5:
				{
				setState(100);
				match(LPAREN);
				setState(101);
				expression(0);
				setState(102);
				match(RPAREN);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(111);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_expression);
					setState(106);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(107);
					((ExpressionContext)_localctx).op = match(OPERATOR);
					setState(108);
					expression(2);
					}
					} 
				}
				setState(113);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,6,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Array_of_positionsContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(DroneParser.LPAREN, 0); }
		public List<Coordinate_literalContext> coordinate_literal() {
			return getRuleContexts(Coordinate_literalContext.class);
		}
		public Coordinate_literalContext coordinate_literal(int i) {
			return getRuleContext(Coordinate_literalContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(DroneParser.RPAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(DroneParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(DroneParser.COMMA, i);
		}
		public Array_of_positionsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_array_of_positions; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterArray_of_positions(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitArray_of_positions(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitArray_of_positions(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Array_of_positionsContext array_of_positions() throws RecognitionException {
		Array_of_positionsContext _localctx = new Array_of_positionsContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_array_of_positions);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(114);
			match(LPAREN);
			setState(115);
			coordinate_literal();
			setState(120);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(116);
				match(COMMA);
				setState(117);
				coordinate_literal();
				}
				}
				setState(122);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(123);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Coordinate_literalContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(DroneParser.LPAREN, 0); }
		public List<TermContext> term() {
			return getRuleContexts(TermContext.class);
		}
		public TermContext term(int i) {
			return getRuleContext(TermContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(DroneParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(DroneParser.COMMA, i);
		}
		public TerminalNode RPAREN() { return getToken(DroneParser.RPAREN, 0); }
		public Coordinate_literalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_coordinate_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterCoordinate_literal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitCoordinate_literal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitCoordinate_literal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Coordinate_literalContext coordinate_literal() throws RecognitionException {
		Coordinate_literalContext _localctx = new Coordinate_literalContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_coordinate_literal);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(125);
			match(LPAREN);
			setState(126);
			term();
			setState(127);
			match(COMMA);
			setState(128);
			term();
			setState(129);
			match(COMMA);
			setState(130);
			term();
			setState(131);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TermContext extends ParserRuleContext {
		public Literal_valueContext literal_value() {
			return getRuleContext(Literal_valueContext.class,0);
		}
		public TerminalNode ID() { return getToken(DroneParser.ID, 0); }
		public TermContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_term; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterTerm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitTerm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitTerm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TermContext term() throws RecognitionException {
		TermContext _localctx = new TermContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_term);
		try {
			setState(135);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case T__9:
			case INT:
			case DOT:
				enterOuterAlt(_localctx, 1);
				{
				setState(133);
				literal_value();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(134);
				match(ID);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Literal_valueContext extends ParserRuleContext {
		public Float_valContext float_val() {
			return getRuleContext(Float_valContext.class,0);
		}
		public UnitContext unit() {
			return getRuleContext(UnitContext.class,0);
		}
		public Int_valContext int_val() {
			return getRuleContext(Int_valContext.class,0);
		}
		public Literal_valueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterLiteral_value(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitLiteral_value(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitLiteral_value(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Literal_valueContext literal_value() throws RecognitionException {
		Literal_valueContext _localctx = new Literal_valueContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_literal_value);
		try {
			setState(146);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(137);
				float_val();
				setState(139);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
				case 1:
					{
					setState(138);
					unit();
					}
					break;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(141);
				int_val();
				setState(143);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
				case 1:
					{
					setState(142);
					unit();
					}
					break;
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(145);
				match(T__9);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnitContext extends ParserRuleContext {
		public UnitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterUnit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitUnit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitUnit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnitContext unit() throws RecognitionException {
		UnitContext _localctx = new UnitContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_unit);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(148);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 30720L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Float_valContext extends ParserRuleContext {
		public List<Int_valContext> int_val() {
			return getRuleContexts(Int_valContext.class);
		}
		public Int_valContext int_val(int i) {
			return getRuleContext(Int_valContext.class,i);
		}
		public TerminalNode DOT() { return getToken(DroneParser.DOT, 0); }
		public Float_valContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_float_val; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterFloat_val(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitFloat_val(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitFloat_val(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Float_valContext float_val() throws RecognitionException {
		Float_valContext _localctx = new Float_valContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_float_val);
		try {
			setState(156);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				enterOuterAlt(_localctx, 1);
				{
				setState(150);
				int_val();
				setState(151);
				match(DOT);
				setState(152);
				int_val();
				}
				break;
			case DOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(154);
				match(DOT);
				setState(155);
				int_val();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Int_valContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(DroneParser.INT, 0); }
		public Int_valContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_int_val; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterInt_val(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitInt_val(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitInt_val(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Int_valContext int_val() throws RecognitionException {
		Int_valContext _localctx = new Int_valContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_int_val);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(158);
			match(INT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 10:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u001b\u00a1\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0005\u0000)\b\u0000\n\u0000\f\u0000,\t"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u00027\b\u0002\n\u0002"+
		"\f\u0002:\t\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0003"+
		"\u0005F\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0003"+
		"\bS\b\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0005\t[\b\t\n"+
		"\t\f\t^\t\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0003\ni\b\n\u0001\n\u0001\n\u0001\n\u0005\nn\b\n\n\n\f\nq"+
		"\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000bw\b\u000b"+
		"\n\u000b\f\u000bz\t\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0003\r\u0088"+
		"\b\r\u0001\u000e\u0001\u000e\u0003\u000e\u008c\b\u000e\u0001\u000e\u0001"+
		"\u000e\u0003\u000e\u0090\b\u000e\u0001\u000e\u0003\u000e\u0093\b\u000e"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0003\u0010\u009d\b\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0000\u0001\u0014\u0012\u0000\u0002\u0004\u0006\b\n\f\u000e"+
		"\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"\u0000\u0002\u0001"+
		"\u0000\u0004\t\u0001\u0000\u000b\u000e\u009f\u0000$\u0001\u0000\u0000"+
		"\u0000\u00020\u0001\u0000\u0000\u0000\u00043\u0001\u0000\u0000\u0000\u0006"+
		"=\u0001\u0000\u0000\u0000\bA\u0001\u0000\u0000\u0000\nE\u0001\u0000\u0000"+
		"\u0000\fG\u0001\u0000\u0000\u0000\u000eM\u0001\u0000\u0000\u0000\u0010"+
		"O\u0001\u0000\u0000\u0000\u0012W\u0001\u0000\u0000\u0000\u0014h\u0001"+
		"\u0000\u0000\u0000\u0016r\u0001\u0000\u0000\u0000\u0018}\u0001\u0000\u0000"+
		"\u0000\u001a\u0087\u0001\u0000\u0000\u0000\u001c\u0092\u0001\u0000\u0000"+
		"\u0000\u001e\u0094\u0001\u0000\u0000\u0000 \u009c\u0001\u0000\u0000\u0000"+
		"\"\u009e\u0001\u0000\u0000\u0000$%\u0003\u0002\u0001\u0000%&\u0003\u0004"+
		"\u0002\u0000&*\u0005\u0017\u0000\u0000\')\u0003\n\u0005\u0000(\'\u0001"+
		"\u0000\u0000\u0000),\u0001\u0000\u0000\u0000*(\u0001\u0000\u0000\u0000"+
		"*+\u0001\u0000\u0000\u0000+-\u0001\u0000\u0000\u0000,*\u0001\u0000\u0000"+
		"\u0000-.\u0005\u0018\u0000\u0000./\u0005\u0000\u0000\u0001/\u0001\u0001"+
		"\u0000\u0000\u000001\u0005\u0001\u0000\u000012\u0003 \u0010\u00002\u0003"+
		"\u0001\u0000\u0000\u000034\u0005\u0002\u0000\u000048\u0005\u0017\u0000"+
		"\u000057\u0003\u0006\u0003\u000065\u0001\u0000\u0000\u00007:\u0001\u0000"+
		"\u0000\u000086\u0001\u0000\u0000\u000089\u0001\u0000\u0000\u00009;\u0001"+
		"\u0000\u0000\u0000:8\u0001\u0000\u0000\u0000;<\u0005\u0018\u0000\u0000"+
		"<\u0005\u0001\u0000\u0000\u0000=>\u0003\u000e\u0007\u0000>?\u0005\u0003"+
		"\u0000\u0000?@\u0003\b\u0004\u0000@\u0007\u0001\u0000\u0000\u0000AB\u0005"+
		"\u0019\u0000\u0000B\t\u0001\u0000\u0000\u0000CF\u0003\f\u0006\u0000DF"+
		"\u0003\u0010\b\u0000EC\u0001\u0000\u0000\u0000ED\u0001\u0000\u0000\u0000"+
		"F\u000b\u0001\u0000\u0000\u0000GH\u0003\u000e\u0007\u0000HI\u0005\u000f"+
		"\u0000\u0000IJ\u0005\u0012\u0000\u0000JK\u0003\u0014\n\u0000KL\u0005\u0013"+
		"\u0000\u0000L\r\u0001\u0000\u0000\u0000MN\u0007\u0000\u0000\u0000N\u000f"+
		"\u0001\u0000\u0000\u0000OP\u0005\u000f\u0000\u0000PR\u0005\u0015\u0000"+
		"\u0000QS\u0003\u0012\t\u0000RQ\u0001\u0000\u0000\u0000RS\u0001\u0000\u0000"+
		"\u0000ST\u0001\u0000\u0000\u0000TU\u0005\u0016\u0000\u0000UV\u0005\u0013"+
		"\u0000\u0000V\u0011\u0001\u0000\u0000\u0000W\\\u0003\u0014\n\u0000XY\u0005"+
		"\u0014\u0000\u0000Y[\u0003\u0014\n\u0000ZX\u0001\u0000\u0000\u0000[^\u0001"+
		"\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\]\u0001\u0000\u0000\u0000"+
		"]\u0013\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000_`\u0006\n\uffff"+
		"\uffff\u0000`i\u0003\u001c\u000e\u0000ai\u0005\u000f\u0000\u0000bi\u0003"+
		"\u0018\f\u0000ci\u0003\u0016\u000b\u0000de\u0005\u0015\u0000\u0000ef\u0003"+
		"\u0014\n\u0000fg\u0005\u0016\u0000\u0000gi\u0001\u0000\u0000\u0000h_\u0001"+
		"\u0000\u0000\u0000ha\u0001\u0000\u0000\u0000hb\u0001\u0000\u0000\u0000"+
		"hc\u0001\u0000\u0000\u0000hd\u0001\u0000\u0000\u0000io\u0001\u0000\u0000"+
		"\u0000jk\n\u0001\u0000\u0000kl\u0005\u001a\u0000\u0000ln\u0003\u0014\n"+
		"\u0002mj\u0001\u0000\u0000\u0000nq\u0001\u0000\u0000\u0000om\u0001\u0000"+
		"\u0000\u0000op\u0001\u0000\u0000\u0000p\u0015\u0001\u0000\u0000\u0000"+
		"qo\u0001\u0000\u0000\u0000rs\u0005\u0015\u0000\u0000sx\u0003\u0018\f\u0000"+
		"tu\u0005\u0014\u0000\u0000uw\u0003\u0018\f\u0000vt\u0001\u0000\u0000\u0000"+
		"wz\u0001\u0000\u0000\u0000xv\u0001\u0000\u0000\u0000xy\u0001\u0000\u0000"+
		"\u0000y{\u0001\u0000\u0000\u0000zx\u0001\u0000\u0000\u0000{|\u0005\u0016"+
		"\u0000\u0000|\u0017\u0001\u0000\u0000\u0000}~\u0005\u0015\u0000\u0000"+
		"~\u007f\u0003\u001a\r\u0000\u007f\u0080\u0005\u0014\u0000\u0000\u0080"+
		"\u0081\u0003\u001a\r\u0000\u0081\u0082\u0005\u0014\u0000\u0000\u0082\u0083"+
		"\u0003\u001a\r\u0000\u0083\u0084\u0005\u0016\u0000\u0000\u0084\u0019\u0001"+
		"\u0000\u0000\u0000\u0085\u0088\u0003\u001c\u000e\u0000\u0086\u0088\u0005"+
		"\u000f\u0000\u0000\u0087\u0085\u0001\u0000\u0000\u0000\u0087\u0086\u0001"+
		"\u0000\u0000\u0000\u0088\u001b\u0001\u0000\u0000\u0000\u0089\u008b\u0003"+
		" \u0010\u0000\u008a\u008c\u0003\u001e\u000f\u0000\u008b\u008a\u0001\u0000"+
		"\u0000\u0000\u008b\u008c\u0001\u0000\u0000\u0000\u008c\u0093\u0001\u0000"+
		"\u0000\u0000\u008d\u008f\u0003\"\u0011\u0000\u008e\u0090\u0003\u001e\u000f"+
		"\u0000\u008f\u008e\u0001\u0000\u0000\u0000\u008f\u0090\u0001\u0000\u0000"+
		"\u0000\u0090\u0093\u0001\u0000\u0000\u0000\u0091\u0093\u0005\n\u0000\u0000"+
		"\u0092\u0089\u0001\u0000\u0000\u0000\u0092\u008d\u0001\u0000\u0000\u0000"+
		"\u0092\u0091\u0001\u0000\u0000\u0000\u0093\u001d\u0001\u0000\u0000\u0000"+
		"\u0094\u0095\u0007\u0001\u0000\u0000\u0095\u001f\u0001\u0000\u0000\u0000"+
		"\u0096\u0097\u0003\"\u0011\u0000\u0097\u0098\u0005\u0011\u0000\u0000\u0098"+
		"\u0099\u0003\"\u0011\u0000\u0099\u009d\u0001\u0000\u0000\u0000\u009a\u009b"+
		"\u0005\u0011\u0000\u0000\u009b\u009d\u0003\"\u0011\u0000\u009c\u0096\u0001"+
		"\u0000\u0000\u0000\u009c\u009a\u0001\u0000\u0000\u0000\u009d!\u0001\u0000"+
		"\u0000\u0000\u009e\u009f\u0005\u0010\u0000\u0000\u009f#\u0001\u0000\u0000"+
		"\u0000\r*8ER\\hox\u0087\u008b\u008f\u0092\u009c";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}