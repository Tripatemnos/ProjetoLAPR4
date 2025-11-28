// Generated from D:/IdeaProjects/sem4pi-2024-2025-sem4pi_2024_2025_g43_v3/shodrone.integrations.plugin.Drone/src/Grammar/Drone.g4 by ANTLR 4.13.2
package Generated;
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
		T__0=1, T__1=2, TYPES=3, VARIABLES=4, INSTRUCTIONS=5, PROGRAMMING=6, LANGUAGE=7, 
		VERSION=8, PI=9, TYPE_NAME=10, IDENTIFIER=11, FLOAT=12, INTEGER=13, TAKEOFF=14, 
		LAND=15, MOVE=16, MOVEPATH=17, MOVECIRCLE=18, HOOVER=19, LIGHTSON=20, 
		LIGHTSOFF=21, BLINK=22, DOT=23, COMMA=24, SEMICOLON=25, LPAREN=26, RPAREN=27, 
		ASSIGN=28, ADD=29, DASH=30, MUL=31, DIV=32, LT=33, GT=34, NEWLINE=35, 
		WS=36;
	public static final int
		RULE_program = 0, RULE_versionHeader = 1, RULE_versionNumber = 2, RULE_typeDescription = 3, 
		RULE_description = 4, RULE_variableDeclaration = 5, RULE_instruction = 6, 
		RULE_expression = 7, RULE_arithmetic = 8, RULE_term = 9, RULE_factor = 10, 
		RULE_point = 11, RULE_arrayOfPoints = 12, RULE_number = 13;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "versionHeader", "versionNumber", "typeDescription", "description", 
			"variableDeclaration", "instruction", "expression", "arithmetic", "term", 
			"factor", "point", "arrayOfPoints", "number"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'\\r'", "'\\n'", "'Types'", "'Variables'", "'Instructions'", "'programming'", 
			"'language'", "'version'", "'PI'", null, null, null, null, "'takeOff'", 
			"'land'", "'move'", "'movePath'", "'moveCircle'", "'hoover'", "'lightsOn'", 
			"'lightsOff'", "'blink'", "'.'", "','", "';'", "'('", "')'", "'='", "'+'", 
			"'-'", "'*'", "'/'", "'<'", "'>'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, "TYPES", "VARIABLES", "INSTRUCTIONS", "PROGRAMMING", 
			"LANGUAGE", "VERSION", "PI", "TYPE_NAME", "IDENTIFIER", "FLOAT", "INTEGER", 
			"TAKEOFF", "LAND", "MOVE", "MOVEPATH", "MOVECIRCLE", "HOOVER", "LIGHTSON", 
			"LIGHTSOFF", "BLINK", "DOT", "COMMA", "SEMICOLON", "LPAREN", "RPAREN", 
			"ASSIGN", "ADD", "DASH", "MUL", "DIV", "LT", "GT", "NEWLINE", "WS"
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
		public VersionHeaderContext versionHeader() {
			return getRuleContext(VersionHeaderContext.class,0);
		}
		public TerminalNode TYPES() { return getToken(DroneParser.TYPES, 0); }
		public TerminalNode VARIABLES() { return getToken(DroneParser.VARIABLES, 0); }
		public TerminalNode INSTRUCTIONS() { return getToken(DroneParser.INSTRUCTIONS, 0); }
		public TerminalNode EOF() { return getToken(DroneParser.EOF, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(DroneParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(DroneParser.NEWLINE, i);
		}
		public List<TypeDescriptionContext> typeDescription() {
			return getRuleContexts(TypeDescriptionContext.class);
		}
		public TypeDescriptionContext typeDescription(int i) {
			return getRuleContext(TypeDescriptionContext.class,i);
		}
		public List<VariableDeclarationContext> variableDeclaration() {
			return getRuleContexts(VariableDeclarationContext.class);
		}
		public VariableDeclarationContext variableDeclaration(int i) {
			return getRuleContext(VariableDeclarationContext.class,i);
		}
		public List<InstructionContext> instruction() {
			return getRuleContexts(InstructionContext.class);
		}
		public InstructionContext instruction(int i) {
			return getRuleContext(InstructionContext.class,i);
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
			setState(28);
			versionHeader();
			setState(32);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(29);
				match(NEWLINE);
				}
				}
				setState(34);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(35);
			match(TYPES);
			setState(39);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(36);
				match(NEWLINE);
				}
				}
				setState(41);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(43); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(42);
				typeDescription();
				}
				}
				setState(45); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==TYPE_NAME );
			setState(47);
			match(VARIABLES);
			setState(51);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(48);
				match(NEWLINE);
				}
				}
				setState(53);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(55); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(54);
				variableDeclaration();
				}
				}
				setState(57); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==TYPE_NAME || _la==LT );
			setState(59);
			match(INSTRUCTIONS);
			setState(63);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(60);
				match(NEWLINE);
				}
				}
				setState(65);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(67); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(66);
				instruction();
				}
				}
				setState(69); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 8372224L) != 0) );
			setState(71);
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
	public static class VersionHeaderContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(DroneParser.IDENTIFIER, 0); }
		public TerminalNode PROGRAMMING() { return getToken(DroneParser.PROGRAMMING, 0); }
		public TerminalNode LANGUAGE() { return getToken(DroneParser.LANGUAGE, 0); }
		public TerminalNode VERSION() { return getToken(DroneParser.VERSION, 0); }
		public VersionNumberContext versionNumber() {
			return getRuleContext(VersionNumberContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(DroneParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(DroneParser.NEWLINE, i);
		}
		public VersionHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterVersionHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitVersionHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitVersionHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VersionHeaderContext versionHeader() throws RecognitionException {
		VersionHeaderContext _localctx = new VersionHeaderContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_versionHeader);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(IDENTIFIER);
			setState(74);
			match(PROGRAMMING);
			setState(75);
			match(LANGUAGE);
			setState(76);
			match(VERSION);
			setState(77);
			versionNumber();
			setState(81);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(78);
					match(NEWLINE);
					}
					} 
				}
				setState(83);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,7,_ctx);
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
	public static class VersionNumberContext extends ParserRuleContext {
		public TerminalNode FLOAT() { return getToken(DroneParser.FLOAT, 0); }
		public VersionNumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionNumber; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterVersionNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitVersionNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitVersionNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VersionNumberContext versionNumber() throws RecognitionException {
		VersionNumberContext _localctx = new VersionNumberContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_versionNumber);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(84);
			match(FLOAT);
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
	public static class TypeDescriptionContext extends ParserRuleContext {
		public TerminalNode TYPE_NAME() { return getToken(DroneParser.TYPE_NAME, 0); }
		public TerminalNode DASH() { return getToken(DroneParser.DASH, 0); }
		public DescriptionContext description() {
			return getRuleContext(DescriptionContext.class,0);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(DroneParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(DroneParser.NEWLINE, i);
		}
		public TypeDescriptionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeDescription; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterTypeDescription(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitTypeDescription(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitTypeDescription(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeDescriptionContext typeDescription() throws RecognitionException {
		TypeDescriptionContext _localctx = new TypeDescriptionContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_typeDescription);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(TYPE_NAME);
			setState(87);
			match(DASH);
			setState(88);
			description();
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(89);
				match(NEWLINE);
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
	public static class DescriptionContext extends ParserRuleContext {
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
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(96); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(95);
				_la = _input.LA(1);
				if ( !(_la==T__0 || _la==T__1) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(98); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==T__0 || _la==T__1 );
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
	public static class VariableDeclarationContext extends ParserRuleContext {
		public TerminalNode TYPE_NAME() { return getToken(DroneParser.TYPE_NAME, 0); }
		public TerminalNode IDENTIFIER() { return getToken(DroneParser.IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(DroneParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(DroneParser.SEMICOLON, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(DroneParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(DroneParser.NEWLINE, i);
		}
		public List<TerminalNode> LT() { return getTokens(DroneParser.LT); }
		public TerminalNode LT(int i) {
			return getToken(DroneParser.LT, i);
		}
		public List<TerminalNode> GT() { return getTokens(DroneParser.GT); }
		public TerminalNode GT(int i) {
			return getToken(DroneParser.GT, i);
		}
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_variableDeclaration);
		int _la;
		try {
			setState(126);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TYPE_NAME:
				enterOuterAlt(_localctx, 1);
				{
				setState(100);
				match(TYPE_NAME);
				setState(101);
				match(IDENTIFIER);
				setState(102);
				match(ASSIGN);
				setState(103);
				expression();
				setState(104);
				match(SEMICOLON);
				setState(108);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(105);
					match(NEWLINE);
					}
					}
					setState(110);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case LT:
				enterOuterAlt(_localctx, 2);
				{
				setState(111);
				match(LT);
				setState(112);
				match(TYPE_NAME);
				setState(113);
				match(GT);
				setState(114);
				match(LT);
				setState(115);
				match(IDENTIFIER);
				setState(116);
				match(GT);
				setState(117);
				match(ASSIGN);
				setState(118);
				expression();
				setState(119);
				match(SEMICOLON);
				setState(123);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(120);
					match(NEWLINE);
					}
					}
					setState(125);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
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
	public static class InstructionContext extends ParserRuleContext {
		public TerminalNode TAKEOFF() { return getToken(DroneParser.TAKEOFF, 0); }
		public TerminalNode LPAREN() { return getToken(DroneParser.LPAREN, 0); }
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
		public TerminalNode RPAREN() { return getToken(DroneParser.RPAREN, 0); }
		public TerminalNode SEMICOLON() { return getToken(DroneParser.SEMICOLON, 0); }
		public List<TerminalNode> NEWLINE() { return getTokens(DroneParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(DroneParser.NEWLINE, i);
		}
		public TerminalNode LAND() { return getToken(DroneParser.LAND, 0); }
		public TerminalNode MOVE() { return getToken(DroneParser.MOVE, 0); }
		public TerminalNode MOVEPATH() { return getToken(DroneParser.MOVEPATH, 0); }
		public ArrayOfPointsContext arrayOfPoints() {
			return getRuleContext(ArrayOfPointsContext.class,0);
		}
		public TerminalNode MOVECIRCLE() { return getToken(DroneParser.MOVECIRCLE, 0); }
		public TerminalNode HOOVER() { return getToken(DroneParser.HOOVER, 0); }
		public TerminalNode LIGHTSON() { return getToken(DroneParser.LIGHTSON, 0); }
		public TerminalNode LIGHTSOFF() { return getToken(DroneParser.LIGHTSOFF, 0); }
		public TerminalNode BLINK() { return getToken(DroneParser.BLINK, 0); }
		public InstructionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_instruction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterInstruction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitInstruction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitInstruction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final InstructionContext instruction() throws RecognitionException {
		InstructionContext _localctx = new InstructionContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_instruction);
		int _la;
		try {
			setState(266);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(128);
				match(TAKEOFF);
				setState(129);
				match(LPAREN);
				setState(130);
				expression();
				setState(131);
				match(COMMA);
				setState(132);
				expression();
				setState(133);
				match(RPAREN);
				setState(134);
				match(SEMICOLON);
				setState(138);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(135);
					match(NEWLINE);
					}
					}
					setState(140);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(141);
				match(LAND);
				setState(142);
				match(LPAREN);
				setState(143);
				expression();
				setState(144);
				match(RPAREN);
				setState(145);
				match(SEMICOLON);
				setState(149);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(146);
					match(NEWLINE);
					}
					}
					setState(151);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(152);
				match(MOVE);
				setState(153);
				match(LPAREN);
				setState(154);
				expression();
				setState(155);
				match(COMMA);
				setState(156);
				expression();
				setState(157);
				match(RPAREN);
				setState(158);
				match(SEMICOLON);
				setState(162);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(159);
					match(NEWLINE);
					}
					}
					setState(164);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(165);
				match(MOVE);
				setState(166);
				match(LPAREN);
				setState(167);
				expression();
				setState(168);
				match(COMMA);
				setState(169);
				expression();
				setState(170);
				match(COMMA);
				setState(171);
				expression();
				setState(172);
				match(RPAREN);
				setState(173);
				match(SEMICOLON);
				setState(177);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(174);
					match(NEWLINE);
					}
					}
					setState(179);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(180);
				match(MOVEPATH);
				setState(181);
				match(LPAREN);
				setState(182);
				arrayOfPoints();
				setState(183);
				match(COMMA);
				setState(184);
				expression();
				setState(185);
				match(RPAREN);
				setState(186);
				match(SEMICOLON);
				setState(190);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(187);
					match(NEWLINE);
					}
					}
					setState(192);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(193);
				match(MOVECIRCLE);
				setState(194);
				match(LPAREN);
				setState(195);
				expression();
				setState(196);
				match(COMMA);
				setState(197);
				expression();
				setState(198);
				match(COMMA);
				setState(199);
				expression();
				setState(200);
				match(RPAREN);
				setState(201);
				match(SEMICOLON);
				setState(205);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(202);
					match(NEWLINE);
					}
					}
					setState(207);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(208);
				match(MOVECIRCLE);
				setState(209);
				match(LPAREN);
				setState(210);
				expression();
				setState(211);
				match(COMMA);
				setState(212);
				expression();
				setState(213);
				match(RPAREN);
				setState(214);
				match(SEMICOLON);
				setState(218);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(215);
					match(NEWLINE);
					}
					}
					setState(220);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(221);
				match(HOOVER);
				setState(222);
				match(LPAREN);
				setState(223);
				expression();
				setState(224);
				match(RPAREN);
				setState(225);
				match(SEMICOLON);
				setState(229);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(226);
					match(NEWLINE);
					}
					}
					setState(231);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(232);
				match(LIGHTSON);
				setState(233);
				match(LPAREN);
				setState(235);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 67123712L) != 0)) {
					{
					setState(234);
					expression();
					}
				}

				setState(237);
				match(RPAREN);
				setState(238);
				match(SEMICOLON);
				setState(242);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(239);
					match(NEWLINE);
					}
					}
					setState(244);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(245);
				match(LIGHTSOFF);
				setState(246);
				match(LPAREN);
				setState(247);
				match(RPAREN);
				setState(248);
				match(SEMICOLON);
				setState(252);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(249);
					match(NEWLINE);
					}
					}
					setState(254);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(255);
				match(BLINK);
				setState(256);
				match(LPAREN);
				setState(257);
				expression();
				setState(258);
				match(RPAREN);
				setState(259);
				match(SEMICOLON);
				setState(263);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NEWLINE) {
					{
					{
					setState(260);
					match(NEWLINE);
					}
					}
					setState(265);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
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
	public static class ExpressionContext extends ParserRuleContext {
		public ArithmeticContext arithmetic() {
			return getRuleContext(ArithmeticContext.class,0);
		}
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
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_expression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(268);
			arithmetic();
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
	public static class ArithmeticContext extends ParserRuleContext {
		public List<TermContext> term() {
			return getRuleContexts(TermContext.class);
		}
		public TermContext term(int i) {
			return getRuleContext(TermContext.class,i);
		}
		public List<TerminalNode> ADD() { return getTokens(DroneParser.ADD); }
		public TerminalNode ADD(int i) {
			return getToken(DroneParser.ADD, i);
		}
		public List<TerminalNode> DASH() { return getTokens(DroneParser.DASH); }
		public TerminalNode DASH(int i) {
			return getToken(DroneParser.DASH, i);
		}
		public ArithmeticContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arithmetic; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterArithmetic(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitArithmetic(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitArithmetic(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArithmeticContext arithmetic() throws RecognitionException {
		ArithmeticContext _localctx = new ArithmeticContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_arithmetic);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(270);
			term();
			setState(275);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==ADD || _la==DASH) {
				{
				{
				setState(271);
				_la = _input.LA(1);
				if ( !(_la==ADD || _la==DASH) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(272);
				term();
				}
				}
				setState(277);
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
	public static class TermContext extends ParserRuleContext {
		public List<FactorContext> factor() {
			return getRuleContexts(FactorContext.class);
		}
		public FactorContext factor(int i) {
			return getRuleContext(FactorContext.class,i);
		}
		public List<TerminalNode> MUL() { return getTokens(DroneParser.MUL); }
		public TerminalNode MUL(int i) {
			return getToken(DroneParser.MUL, i);
		}
		public List<TerminalNode> DIV() { return getTokens(DroneParser.DIV); }
		public TerminalNode DIV(int i) {
			return getToken(DroneParser.DIV, i);
		}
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
		enterRule(_localctx, 18, RULE_term);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(278);
			factor();
			setState(283);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==MUL || _la==DIV) {
				{
				{
				setState(279);
				_la = _input.LA(1);
				if ( !(_la==MUL || _la==DIV) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(280);
				factor();
				}
				}
				setState(285);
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
	public static class FactorContext extends ParserRuleContext {
		public NumberContext number() {
			return getRuleContext(NumberContext.class,0);
		}
		public TerminalNode PI() { return getToken(DroneParser.PI, 0); }
		public TerminalNode IDENTIFIER() { return getToken(DroneParser.IDENTIFIER, 0); }
		public PointContext point() {
			return getRuleContext(PointContext.class,0);
		}
		public ArrayOfPointsContext arrayOfPoints() {
			return getRuleContext(ArrayOfPointsContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(DroneParser.LPAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(DroneParser.RPAREN, 0); }
		public FactorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_factor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterFactor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitFactor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitFactor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FactorContext factor() throws RecognitionException {
		FactorContext _localctx = new FactorContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_factor);
		try {
			setState(295);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,28,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(286);
				number();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(287);
				match(PI);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(288);
				match(IDENTIFIER);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(289);
				point();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(290);
				arrayOfPoints();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(291);
				match(LPAREN);
				setState(292);
				expression();
				setState(293);
				match(RPAREN);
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
	public static class PointContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(DroneParser.LPAREN, 0); }
		public List<TerminalNode> FLOAT() { return getTokens(DroneParser.FLOAT); }
		public TerminalNode FLOAT(int i) {
			return getToken(DroneParser.FLOAT, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(DroneParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(DroneParser.COMMA, i);
		}
		public TerminalNode RPAREN() { return getToken(DroneParser.RPAREN, 0); }
		public PointContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_point; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterPoint(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitPoint(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitPoint(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PointContext point() throws RecognitionException {
		PointContext _localctx = new PointContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_point);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(297);
			match(LPAREN);
			setState(298);
			match(FLOAT);
			setState(299);
			match(COMMA);
			setState(300);
			match(FLOAT);
			setState(301);
			match(COMMA);
			setState(302);
			match(FLOAT);
			setState(303);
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
	public static class ArrayOfPointsContext extends ParserRuleContext {
		public List<TerminalNode> LPAREN() { return getTokens(DroneParser.LPAREN); }
		public TerminalNode LPAREN(int i) {
			return getToken(DroneParser.LPAREN, i);
		}
		public List<PointContext> point() {
			return getRuleContexts(PointContext.class);
		}
		public PointContext point(int i) {
			return getRuleContext(PointContext.class,i);
		}
		public List<TerminalNode> RPAREN() { return getTokens(DroneParser.RPAREN); }
		public TerminalNode RPAREN(int i) {
			return getToken(DroneParser.RPAREN, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(DroneParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(DroneParser.COMMA, i);
		}
		public ArrayOfPointsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayOfPoints; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterArrayOfPoints(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitArrayOfPoints(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitArrayOfPoints(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayOfPointsContext arrayOfPoints() throws RecognitionException {
		ArrayOfPointsContext _localctx = new ArrayOfPointsContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_arrayOfPoints);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(305);
			match(LPAREN);
			setState(306);
			match(LPAREN);
			setState(307);
			point();
			setState(312);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(308);
				match(COMMA);
				setState(309);
				point();
				}
				}
				setState(314);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(315);
			match(RPAREN);
			setState(316);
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
	public static class NumberContext extends ParserRuleContext {
		public TerminalNode FLOAT() { return getToken(DroneParser.FLOAT, 0); }
		public TerminalNode INTEGER() { return getToken(DroneParser.INTEGER, 0); }
		public NumberContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_number; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).enterNumber(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof DroneListener ) ((DroneListener)listener).exitNumber(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof DroneVisitor ) return ((DroneVisitor<? extends T>)visitor).visitNumber(this);
			else return visitor.visitChildren(this);
		}
	}

	public final NumberContext number() throws RecognitionException {
		NumberContext _localctx = new NumberContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_number);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(318);
			_la = _input.LA(1);
			if ( !(_la==FLOAT || _la==INTEGER) ) {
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

	public static final String _serializedATN =
		"\u0004\u0001$\u0141\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0005\u0000\u001f\b"+
		"\u0000\n\u0000\f\u0000\"\t\u0000\u0001\u0000\u0001\u0000\u0005\u0000&"+
		"\b\u0000\n\u0000\f\u0000)\t\u0000\u0001\u0000\u0004\u0000,\b\u0000\u000b"+
		"\u0000\f\u0000-\u0001\u0000\u0001\u0000\u0005\u00002\b\u0000\n\u0000\f"+
		"\u00005\t\u0000\u0001\u0000\u0004\u00008\b\u0000\u000b\u0000\f\u00009"+
		"\u0001\u0000\u0001\u0000\u0005\u0000>\b\u0000\n\u0000\f\u0000A\t\u0000"+
		"\u0001\u0000\u0004\u0000D\b\u0000\u000b\u0000\f\u0000E\u0001\u0000\u0001"+
		"\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0005\u0001P\b\u0001\n\u0001\f\u0001S\t\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003[\b"+
		"\u0003\n\u0003\f\u0003^\t\u0003\u0001\u0004\u0004\u0004a\b\u0004\u000b"+
		"\u0004\f\u0004b\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0005\u0005k\b\u0005\n\u0005\f\u0005n\t\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005z\b\u0005\n\u0005"+
		"\f\u0005}\t\u0005\u0003\u0005\u007f\b\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005"+
		"\u0006\u0089\b\u0006\n\u0006\f\u0006\u008c\t\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u0094\b\u0006"+
		"\n\u0006\f\u0006\u0097\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u00a1"+
		"\b\u0006\n\u0006\f\u0006\u00a4\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0005\u0006\u00b0\b\u0006\n\u0006\f\u0006\u00b3\t\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0005\u0006\u00bd\b\u0006\n\u0006\f\u0006\u00c0\t\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u00cc\b\u0006"+
		"\n\u0006\f\u0006\u00cf\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u00d9"+
		"\b\u0006\n\u0006\f\u0006\u00dc\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u00e4\b\u0006\n\u0006"+
		"\f\u0006\u00e7\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006"+
		"\u00ec\b\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0005\u0006\u00f1\b"+
		"\u0006\n\u0006\f\u0006\u00f4\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0005\u0006\u00fb\b\u0006\n\u0006\f\u0006\u00fe"+
		"\t\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006\u0106\b\u0006\n\u0006\f\u0006\u0109\t\u0006\u0003\u0006"+
		"\u010b\b\u0006\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0005\b"+
		"\u0112\b\b\n\b\f\b\u0115\t\b\u0001\t\u0001\t\u0001\t\u0005\t\u011a\b\t"+
		"\n\t\f\t\u011d\t\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0003\n\u0128\b\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0005\f\u0137\b\f\n\f\f\f\u013a\t\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0000\u0000\u000e\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u0000\u0004"+
		"\u0001\u0000\u0001\u0002\u0001\u0000\u001d\u001e\u0001\u0000\u001f \u0001"+
		"\u0000\f\r\u015d\u0000\u001c\u0001\u0000\u0000\u0000\u0002I\u0001\u0000"+
		"\u0000\u0000\u0004T\u0001\u0000\u0000\u0000\u0006V\u0001\u0000\u0000\u0000"+
		"\b`\u0001\u0000\u0000\u0000\n~\u0001\u0000\u0000\u0000\f\u010a\u0001\u0000"+
		"\u0000\u0000\u000e\u010c\u0001\u0000\u0000\u0000\u0010\u010e\u0001\u0000"+
		"\u0000\u0000\u0012\u0116\u0001\u0000\u0000\u0000\u0014\u0127\u0001\u0000"+
		"\u0000\u0000\u0016\u0129\u0001\u0000\u0000\u0000\u0018\u0131\u0001\u0000"+
		"\u0000\u0000\u001a\u013e\u0001\u0000\u0000\u0000\u001c \u0003\u0002\u0001"+
		"\u0000\u001d\u001f\u0005#\u0000\u0000\u001e\u001d\u0001\u0000\u0000\u0000"+
		"\u001f\"\u0001\u0000\u0000\u0000 \u001e\u0001\u0000\u0000\u0000 !\u0001"+
		"\u0000\u0000\u0000!#\u0001\u0000\u0000\u0000\" \u0001\u0000\u0000\u0000"+
		"#\'\u0005\u0003\u0000\u0000$&\u0005#\u0000\u0000%$\u0001\u0000\u0000\u0000"+
		"&)\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000\'(\u0001\u0000\u0000"+
		"\u0000(+\u0001\u0000\u0000\u0000)\'\u0001\u0000\u0000\u0000*,\u0003\u0006"+
		"\u0003\u0000+*\u0001\u0000\u0000\u0000,-\u0001\u0000\u0000\u0000-+\u0001"+
		"\u0000\u0000\u0000-.\u0001\u0000\u0000\u0000./\u0001\u0000\u0000\u0000"+
		"/3\u0005\u0004\u0000\u000002\u0005#\u0000\u000010\u0001\u0000\u0000\u0000"+
		"25\u0001\u0000\u0000\u000031\u0001\u0000\u0000\u000034\u0001\u0000\u0000"+
		"\u000047\u0001\u0000\u0000\u000053\u0001\u0000\u0000\u000068\u0003\n\u0005"+
		"\u000076\u0001\u0000\u0000\u000089\u0001\u0000\u0000\u000097\u0001\u0000"+
		"\u0000\u00009:\u0001\u0000\u0000\u0000:;\u0001\u0000\u0000\u0000;?\u0005"+
		"\u0005\u0000\u0000<>\u0005#\u0000\u0000=<\u0001\u0000\u0000\u0000>A\u0001"+
		"\u0000\u0000\u0000?=\u0001\u0000\u0000\u0000?@\u0001\u0000\u0000\u0000"+
		"@C\u0001\u0000\u0000\u0000A?\u0001\u0000\u0000\u0000BD\u0003\f\u0006\u0000"+
		"CB\u0001\u0000\u0000\u0000DE\u0001\u0000\u0000\u0000EC\u0001\u0000\u0000"+
		"\u0000EF\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GH\u0005\u0000"+
		"\u0000\u0001H\u0001\u0001\u0000\u0000\u0000IJ\u0005\u000b\u0000\u0000"+
		"JK\u0005\u0006\u0000\u0000KL\u0005\u0007\u0000\u0000LM\u0005\b\u0000\u0000"+
		"MQ\u0003\u0004\u0002\u0000NP\u0005#\u0000\u0000ON\u0001\u0000\u0000\u0000"+
		"PS\u0001\u0000\u0000\u0000QO\u0001\u0000\u0000\u0000QR\u0001\u0000\u0000"+
		"\u0000R\u0003\u0001\u0000\u0000\u0000SQ\u0001\u0000\u0000\u0000TU\u0005"+
		"\f\u0000\u0000U\u0005\u0001\u0000\u0000\u0000VW\u0005\n\u0000\u0000WX"+
		"\u0005\u001e\u0000\u0000X\\\u0003\b\u0004\u0000Y[\u0005#\u0000\u0000Z"+
		"Y\u0001\u0000\u0000\u0000[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000"+
		"\u0000\\]\u0001\u0000\u0000\u0000]\u0007\u0001\u0000\u0000\u0000^\\\u0001"+
		"\u0000\u0000\u0000_a\u0007\u0000\u0000\u0000`_\u0001\u0000\u0000\u0000"+
		"ab\u0001\u0000\u0000\u0000b`\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000"+
		"\u0000c\t\u0001\u0000\u0000\u0000de\u0005\n\u0000\u0000ef\u0005\u000b"+
		"\u0000\u0000fg\u0005\u001c\u0000\u0000gh\u0003\u000e\u0007\u0000hl\u0005"+
		"\u0019\u0000\u0000ik\u0005#\u0000\u0000ji\u0001\u0000\u0000\u0000kn\u0001"+
		"\u0000\u0000\u0000lj\u0001\u0000\u0000\u0000lm\u0001\u0000\u0000\u0000"+
		"m\u007f\u0001\u0000\u0000\u0000nl\u0001\u0000\u0000\u0000op\u0005!\u0000"+
		"\u0000pq\u0005\n\u0000\u0000qr\u0005\"\u0000\u0000rs\u0005!\u0000\u0000"+
		"st\u0005\u000b\u0000\u0000tu\u0005\"\u0000\u0000uv\u0005\u001c\u0000\u0000"+
		"vw\u0003\u000e\u0007\u0000w{\u0005\u0019\u0000\u0000xz\u0005#\u0000\u0000"+
		"yx\u0001\u0000\u0000\u0000z}\u0001\u0000\u0000\u0000{y\u0001\u0000\u0000"+
		"\u0000{|\u0001\u0000\u0000\u0000|\u007f\u0001\u0000\u0000\u0000}{\u0001"+
		"\u0000\u0000\u0000~d\u0001\u0000\u0000\u0000~o\u0001\u0000\u0000\u0000"+
		"\u007f\u000b\u0001\u0000\u0000\u0000\u0080\u0081\u0005\u000e\u0000\u0000"+
		"\u0081\u0082\u0005\u001a\u0000\u0000\u0082\u0083\u0003\u000e\u0007\u0000"+
		"\u0083\u0084\u0005\u0018\u0000\u0000\u0084\u0085\u0003\u000e\u0007\u0000"+
		"\u0085\u0086\u0005\u001b\u0000\u0000\u0086\u008a\u0005\u0019\u0000\u0000"+
		"\u0087\u0089\u0005#\u0000\u0000\u0088\u0087\u0001\u0000\u0000\u0000\u0089"+
		"\u008c\u0001\u0000\u0000\u0000\u008a\u0088\u0001\u0000\u0000\u0000\u008a"+
		"\u008b\u0001\u0000\u0000\u0000\u008b\u010b\u0001\u0000\u0000\u0000\u008c"+
		"\u008a\u0001\u0000\u0000\u0000\u008d\u008e\u0005\u000f\u0000\u0000\u008e"+
		"\u008f\u0005\u001a\u0000\u0000\u008f\u0090\u0003\u000e\u0007\u0000\u0090"+
		"\u0091\u0005\u001b\u0000\u0000\u0091\u0095\u0005\u0019\u0000\u0000\u0092"+
		"\u0094\u0005#\u0000\u0000\u0093\u0092\u0001\u0000\u0000\u0000\u0094\u0097"+
		"\u0001\u0000\u0000\u0000\u0095\u0093\u0001\u0000\u0000\u0000\u0095\u0096"+
		"\u0001\u0000\u0000\u0000\u0096\u010b\u0001\u0000\u0000\u0000\u0097\u0095"+
		"\u0001\u0000\u0000\u0000\u0098\u0099\u0005\u0010\u0000\u0000\u0099\u009a"+
		"\u0005\u001a\u0000\u0000\u009a\u009b\u0003\u000e\u0007\u0000\u009b\u009c"+
		"\u0005\u0018\u0000\u0000\u009c\u009d\u0003\u000e\u0007\u0000\u009d\u009e"+
		"\u0005\u001b\u0000\u0000\u009e\u00a2\u0005\u0019\u0000\u0000\u009f\u00a1"+
		"\u0005#\u0000\u0000\u00a0\u009f\u0001\u0000\u0000\u0000\u00a1\u00a4\u0001"+
		"\u0000\u0000\u0000\u00a2\u00a0\u0001\u0000\u0000\u0000\u00a2\u00a3\u0001"+
		"\u0000\u0000\u0000\u00a3\u010b\u0001\u0000\u0000\u0000\u00a4\u00a2\u0001"+
		"\u0000\u0000\u0000\u00a5\u00a6\u0005\u0010\u0000\u0000\u00a6\u00a7\u0005"+
		"\u001a\u0000\u0000\u00a7\u00a8\u0003\u000e\u0007\u0000\u00a8\u00a9\u0005"+
		"\u0018\u0000\u0000\u00a9\u00aa\u0003\u000e\u0007\u0000\u00aa\u00ab\u0005"+
		"\u0018\u0000\u0000\u00ab\u00ac\u0003\u000e\u0007\u0000\u00ac\u00ad\u0005"+
		"\u001b\u0000\u0000\u00ad\u00b1\u0005\u0019\u0000\u0000\u00ae\u00b0\u0005"+
		"#\u0000\u0000\u00af\u00ae\u0001\u0000\u0000\u0000\u00b0\u00b3\u0001\u0000"+
		"\u0000\u0000\u00b1\u00af\u0001\u0000\u0000\u0000\u00b1\u00b2\u0001\u0000"+
		"\u0000\u0000\u00b2\u010b\u0001\u0000\u0000\u0000\u00b3\u00b1\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b5\u0005\u0011\u0000\u0000\u00b5\u00b6\u0005\u001a"+
		"\u0000\u0000\u00b6\u00b7\u0003\u0018\f\u0000\u00b7\u00b8\u0005\u0018\u0000"+
		"\u0000\u00b8\u00b9\u0003\u000e\u0007\u0000\u00b9\u00ba\u0005\u001b\u0000"+
		"\u0000\u00ba\u00be\u0005\u0019\u0000\u0000\u00bb\u00bd\u0005#\u0000\u0000"+
		"\u00bc\u00bb\u0001\u0000\u0000\u0000\u00bd\u00c0\u0001\u0000\u0000\u0000"+
		"\u00be\u00bc\u0001\u0000\u0000\u0000\u00be\u00bf\u0001\u0000\u0000\u0000"+
		"\u00bf\u010b\u0001\u0000\u0000\u0000\u00c0\u00be\u0001\u0000\u0000\u0000"+
		"\u00c1\u00c2\u0005\u0012\u0000\u0000\u00c2\u00c3\u0005\u001a\u0000\u0000"+
		"\u00c3\u00c4\u0003\u000e\u0007\u0000\u00c4\u00c5\u0005\u0018\u0000\u0000"+
		"\u00c5\u00c6\u0003\u000e\u0007\u0000\u00c6\u00c7\u0005\u0018\u0000\u0000"+
		"\u00c7\u00c8\u0003\u000e\u0007\u0000\u00c8\u00c9\u0005\u001b\u0000\u0000"+
		"\u00c9\u00cd\u0005\u0019\u0000\u0000\u00ca\u00cc\u0005#\u0000\u0000\u00cb"+
		"\u00ca\u0001\u0000\u0000\u0000\u00cc\u00cf\u0001\u0000\u0000\u0000\u00cd"+
		"\u00cb\u0001\u0000\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000\u00ce"+
		"\u010b\u0001\u0000\u0000\u0000\u00cf\u00cd\u0001\u0000\u0000\u0000\u00d0"+
		"\u00d1\u0005\u0012\u0000\u0000\u00d1\u00d2\u0005\u001a\u0000\u0000\u00d2"+
		"\u00d3\u0003\u000e\u0007\u0000\u00d3\u00d4\u0005\u0018\u0000\u0000\u00d4"+
		"\u00d5\u0003\u000e\u0007\u0000\u00d5\u00d6\u0005\u001b\u0000\u0000\u00d6"+
		"\u00da\u0005\u0019\u0000\u0000\u00d7\u00d9\u0005#\u0000\u0000\u00d8\u00d7"+
		"\u0001\u0000\u0000\u0000\u00d9\u00dc\u0001\u0000\u0000\u0000\u00da\u00d8"+
		"\u0001\u0000\u0000\u0000\u00da\u00db\u0001\u0000\u0000\u0000\u00db\u010b"+
		"\u0001\u0000\u0000\u0000\u00dc\u00da\u0001\u0000\u0000\u0000\u00dd\u00de"+
		"\u0005\u0013\u0000\u0000\u00de\u00df\u0005\u001a\u0000\u0000\u00df\u00e0"+
		"\u0003\u000e\u0007\u0000\u00e0\u00e1\u0005\u001b\u0000\u0000\u00e1\u00e5"+
		"\u0005\u0019\u0000\u0000\u00e2\u00e4\u0005#\u0000\u0000\u00e3\u00e2\u0001"+
		"\u0000\u0000\u0000\u00e4\u00e7\u0001\u0000\u0000\u0000\u00e5\u00e3\u0001"+
		"\u0000\u0000\u0000\u00e5\u00e6\u0001\u0000\u0000\u0000\u00e6\u010b\u0001"+
		"\u0000\u0000\u0000\u00e7\u00e5\u0001\u0000\u0000\u0000\u00e8\u00e9\u0005"+
		"\u0014\u0000\u0000\u00e9\u00eb\u0005\u001a\u0000\u0000\u00ea\u00ec\u0003"+
		"\u000e\u0007\u0000\u00eb\u00ea\u0001\u0000\u0000\u0000\u00eb\u00ec\u0001"+
		"\u0000\u0000\u0000\u00ec\u00ed\u0001\u0000\u0000\u0000\u00ed\u00ee\u0005"+
		"\u001b\u0000\u0000\u00ee\u00f2\u0005\u0019\u0000\u0000\u00ef\u00f1\u0005"+
		"#\u0000\u0000\u00f0\u00ef\u0001\u0000\u0000\u0000\u00f1\u00f4\u0001\u0000"+
		"\u0000\u0000\u00f2\u00f0\u0001\u0000\u0000\u0000\u00f2\u00f3\u0001\u0000"+
		"\u0000\u0000\u00f3\u010b\u0001\u0000\u0000\u0000\u00f4\u00f2\u0001\u0000"+
		"\u0000\u0000\u00f5\u00f6\u0005\u0015\u0000\u0000\u00f6\u00f7\u0005\u001a"+
		"\u0000\u0000\u00f7\u00f8\u0005\u001b\u0000\u0000\u00f8\u00fc\u0005\u0019"+
		"\u0000\u0000\u00f9\u00fb\u0005#\u0000\u0000\u00fa\u00f9\u0001\u0000\u0000"+
		"\u0000\u00fb\u00fe\u0001\u0000\u0000\u0000\u00fc\u00fa\u0001\u0000\u0000"+
		"\u0000\u00fc\u00fd\u0001\u0000\u0000\u0000\u00fd\u010b\u0001\u0000\u0000"+
		"\u0000\u00fe\u00fc\u0001\u0000\u0000\u0000\u00ff\u0100\u0005\u0016\u0000"+
		"\u0000\u0100\u0101\u0005\u001a\u0000\u0000\u0101\u0102\u0003\u000e\u0007"+
		"\u0000\u0102\u0103\u0005\u001b\u0000\u0000\u0103\u0107\u0005\u0019\u0000"+
		"\u0000\u0104\u0106\u0005#\u0000\u0000\u0105\u0104\u0001\u0000\u0000\u0000"+
		"\u0106\u0109\u0001\u0000\u0000\u0000\u0107\u0105\u0001\u0000\u0000\u0000"+
		"\u0107\u0108\u0001\u0000\u0000\u0000\u0108\u010b\u0001\u0000\u0000\u0000"+
		"\u0109\u0107\u0001\u0000\u0000\u0000\u010a\u0080\u0001\u0000\u0000\u0000"+
		"\u010a\u008d\u0001\u0000\u0000\u0000\u010a\u0098\u0001\u0000\u0000\u0000"+
		"\u010a\u00a5\u0001\u0000\u0000\u0000\u010a\u00b4\u0001\u0000\u0000\u0000"+
		"\u010a\u00c1\u0001\u0000\u0000\u0000\u010a\u00d0\u0001\u0000\u0000\u0000"+
		"\u010a\u00dd\u0001\u0000\u0000\u0000\u010a\u00e8\u0001\u0000\u0000\u0000"+
		"\u010a\u00f5\u0001\u0000\u0000\u0000\u010a\u00ff\u0001\u0000\u0000\u0000"+
		"\u010b\r\u0001\u0000\u0000\u0000\u010c\u010d\u0003\u0010\b\u0000\u010d"+
		"\u000f\u0001\u0000\u0000\u0000\u010e\u0113\u0003\u0012\t\u0000\u010f\u0110"+
		"\u0007\u0001\u0000\u0000\u0110\u0112\u0003\u0012\t\u0000\u0111\u010f\u0001"+
		"\u0000\u0000\u0000\u0112\u0115\u0001\u0000\u0000\u0000\u0113\u0111\u0001"+
		"\u0000\u0000\u0000\u0113\u0114\u0001\u0000\u0000\u0000\u0114\u0011\u0001"+
		"\u0000\u0000\u0000\u0115\u0113\u0001\u0000\u0000\u0000\u0116\u011b\u0003"+
		"\u0014\n\u0000\u0117\u0118\u0007\u0002\u0000\u0000\u0118\u011a\u0003\u0014"+
		"\n\u0000\u0119\u0117\u0001\u0000\u0000\u0000\u011a\u011d\u0001\u0000\u0000"+
		"\u0000\u011b\u0119\u0001\u0000\u0000\u0000\u011b\u011c\u0001\u0000\u0000"+
		"\u0000\u011c\u0013\u0001\u0000\u0000\u0000\u011d\u011b\u0001\u0000\u0000"+
		"\u0000\u011e\u0128\u0003\u001a\r\u0000\u011f\u0128\u0005\t\u0000\u0000"+
		"\u0120\u0128\u0005\u000b\u0000\u0000\u0121\u0128\u0003\u0016\u000b\u0000"+
		"\u0122\u0128\u0003\u0018\f\u0000\u0123\u0124\u0005\u001a\u0000\u0000\u0124"+
		"\u0125\u0003\u000e\u0007\u0000\u0125\u0126\u0005\u001b\u0000\u0000\u0126"+
		"\u0128\u0001\u0000\u0000\u0000\u0127\u011e\u0001\u0000\u0000\u0000\u0127"+
		"\u011f\u0001\u0000\u0000\u0000\u0127\u0120\u0001\u0000\u0000\u0000\u0127"+
		"\u0121\u0001\u0000\u0000\u0000\u0127\u0122\u0001\u0000\u0000\u0000\u0127"+
		"\u0123\u0001\u0000\u0000\u0000\u0128\u0015\u0001\u0000\u0000\u0000\u0129"+
		"\u012a\u0005\u001a\u0000\u0000\u012a\u012b\u0005\f\u0000\u0000\u012b\u012c"+
		"\u0005\u0018\u0000\u0000\u012c\u012d\u0005\f\u0000\u0000\u012d\u012e\u0005"+
		"\u0018\u0000\u0000\u012e\u012f\u0005\f\u0000\u0000\u012f\u0130\u0005\u001b"+
		"\u0000\u0000\u0130\u0017\u0001\u0000\u0000\u0000\u0131\u0132\u0005\u001a"+
		"\u0000\u0000\u0132\u0133\u0005\u001a\u0000\u0000\u0133\u0138\u0003\u0016"+
		"\u000b\u0000\u0134\u0135\u0005\u0018\u0000\u0000\u0135\u0137\u0003\u0016"+
		"\u000b\u0000\u0136\u0134\u0001\u0000\u0000\u0000\u0137\u013a\u0001\u0000"+
		"\u0000\u0000\u0138\u0136\u0001\u0000\u0000\u0000\u0138\u0139\u0001\u0000"+
		"\u0000\u0000\u0139\u013b\u0001\u0000\u0000\u0000\u013a\u0138\u0001\u0000"+
		"\u0000\u0000\u013b\u013c\u0005\u001b\u0000\u0000\u013c\u013d\u0005\u001b"+
		"\u0000\u0000\u013d\u0019\u0001\u0000\u0000\u0000\u013e\u013f\u0007\u0003"+
		"\u0000\u0000\u013f\u001b\u0001\u0000\u0000\u0000\u001e \'-39?EQ\\bl{~"+
		"\u008a\u0095\u00a2\u00b1\u00be\u00cd\u00da\u00e5\u00eb\u00f2\u00fc\u0107"+
		"\u010a\u0113\u011b\u0127\u0138";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}