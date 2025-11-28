// Generated from C:/LAPR4/sem4pi-2024-2025-sem4pi_2024_2025_g43/docs/Sprint3/LPROG_Gramaticas/ShowProposalEval.g4 by ANTLR 4.13.2
package eapli.shodrone.dsl.autogen.proposal;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ShowProposalEvalParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, T__3=4, T__4=5, T__5=6, T__6=7, T__7=8, T__8=9, 
		T__9=10, T__10=11, T__11=12, T__12=13, T__13=14, T__14=15, T__15=16, T__16=17, 
		T__17=18, T__18=19, T__19=20, T__20=21, T__21=22, ATTRIBUTE=23, NEWLINE=24, 
		SPACE=25, SEPARATOR=26;
	public static final int
		RULE_program = 0, RULE_header = 1, RULE_email_body = 2, RULE_attatchements = 3, 
		RULE_attachements = 4, RULE_drones = 5, RULE_droneList = 6, RULE_drone = 7, 
		RULE_figures = 8, RULE_figureList = 9, RULE_figure = 10, RULE_attribute = 11;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "header", "email_body", "attatchements", "attachements", "drones", 
			"droneList", "drone", "figures", "figureList", "figure", "attribute"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'Dear,'", "'Reference'", "'/'", "'Show Proposal'", "'is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.'", 
			"'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test\\u00A9 technology before being presented to the client. In the link'", 
			"'there is a video with a simulation of the proposed show.'", "'With the application of AI-Test\\u00A9, a Shodrone exclusive, we are confident in offering liability insurance in the amount of'", 
			"'for the show. Detailed show data is presented in the attachment.'", 
			"'Looking forward to hearing from you soon.'", "'Best regards,'", "'CRM Manager'", 
			"'Attachment \\u2013 Show Details'", "'Location \\u2013'", "'Date \\u2013'", 
			"'Time \\u2013'", "'Duration \\u2013'", "'minutes'", "'#List of used drones'", 
			"'...'", "'units.'", "'#List of figures'", null, null, "' '"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, null, null, null, null, "ATTRIBUTE", 
			"NEWLINE", "SPACE", "SEPARATOR"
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
	public String getGrammarFileName() { return "ShowProposalEval.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ShowProposalEvalParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public HeaderContext header() {
			return getRuleContext(HeaderContext.class,0);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(24);
			match(T__0);
			setState(25);
			match(NEWLINE);
			setState(26);
			attribute();
			setState(27);
			match(NEWLINE);
			setState(28);
			attribute();
			setState(29);
			match(NEWLINE);
			setState(30);
			attribute();
			setState(31);
			match(NEWLINE);
			setState(32);
			attribute();
			setState(33);
			match(NEWLINE);
			setState(34);
			match(NEWLINE);
			setState(35);
			header();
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
	public static class HeaderContext extends ParserRuleContext {
		public List<TerminalNode> SPACE() { return getTokens(ShowProposalEvalParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(ShowProposalEvalParser.SPACE, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public Email_bodyContext email_body() {
			return getRuleContext(Email_bodyContext.class,0);
		}
		public AttatchementsContext attatchements() {
			return getRuleContext(AttatchementsContext.class,0);
		}
		public HeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_header; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HeaderContext header() throws RecognitionException {
		HeaderContext _localctx = new HeaderContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_header);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(37);
			match(T__1);
			setState(38);
			match(SPACE);
			setState(39);
			attribute();
			setState(40);
			match(SPACE);
			setState(41);
			match(T__2);
			setState(42);
			match(SPACE);
			setState(43);
			attribute();
			setState(44);
			match(NEWLINE);
			setState(45);
			match(T__3);
			setState(46);
			match(NEWLINE);
			setState(47);
			match(NEWLINE);
			setState(48);
			email_body();
			setState(49);
			match(NEWLINE);
			setState(50);
			match(NEWLINE);
			setState(51);
			attatchements();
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
	public static class Email_bodyContext extends ParserRuleContext {
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<TerminalNode> SPACE() { return getTokens(ShowProposalEvalParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(ShowProposalEvalParser.SPACE, i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public Email_bodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_email_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterEmail_body(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitEmail_body(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitEmail_body(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Email_bodyContext email_body() throws RecognitionException {
		Email_bodyContext _localctx = new Email_bodyContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_email_body);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(53);
			attribute();
			setState(54);
			match(SPACE);
			setState(55);
			match(T__4);
			setState(56);
			match(NEWLINE);
			setState(57);
			match(T__5);
			setState(58);
			match(SPACE);
			setState(59);
			attribute();
			setState(60);
			match(SPACE);
			setState(61);
			match(T__6);
			setState(62);
			match(NEWLINE);
			setState(63);
			match(NEWLINE);
			setState(64);
			match(T__7);
			setState(65);
			match(SPACE);
			setState(66);
			attribute();
			setState(67);
			match(SPACE);
			setState(68);
			match(T__8);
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
	public static class AttatchementsContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public AttachementsContext attachements() {
			return getRuleContext(AttachementsContext.class,0);
		}
		public AttatchementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attatchements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterAttatchements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitAttatchements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitAttatchements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttatchementsContext attatchements() throws RecognitionException {
		AttatchementsContext _localctx = new AttatchementsContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_attatchements);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(70);
			match(T__9);
			setState(71);
			match(NEWLINE);
			setState(72);
			match(NEWLINE);
			setState(73);
			match(T__10);
			setState(74);
			match(NEWLINE);
			setState(75);
			match(NEWLINE);
			setState(76);
			attribute();
			setState(77);
			match(NEWLINE);
			setState(78);
			match(T__11);
			setState(79);
			match(NEWLINE);
			setState(80);
			match(NEWLINE);
			setState(81);
			attribute();
			setState(82);
			match(NEWLINE);
			setState(83);
			match(NEWLINE);
			setState(84);
			attachements();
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
	public static class AttachementsContext extends ParserRuleContext {
		public List<TerminalNode> SPACE() { return getTokens(ShowProposalEvalParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(ShowProposalEvalParser.SPACE, i);
		}
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public DronesContext drones() {
			return getRuleContext(DronesContext.class,0);
		}
		public AttachementsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attachements; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterAttachements(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitAttachements(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitAttachements(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttachementsContext attachements() throws RecognitionException {
		AttachementsContext _localctx = new AttachementsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_attachements);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(86);
			match(T__12);
			setState(87);
			match(SPACE);
			setState(88);
			attribute();
			setState(89);
			match(NEWLINE);
			setState(90);
			match(NEWLINE);
			setState(91);
			match(T__13);
			setState(92);
			match(SPACE);
			setState(93);
			attribute();
			setState(94);
			match(NEWLINE);
			setState(95);
			match(T__14);
			setState(96);
			match(SPACE);
			setState(97);
			attribute();
			setState(98);
			match(NEWLINE);
			setState(99);
			match(T__15);
			setState(100);
			match(SPACE);
			setState(101);
			attribute();
			setState(102);
			match(NEWLINE);
			setState(103);
			match(T__16);
			setState(104);
			match(SPACE);
			setState(105);
			attribute();
			setState(106);
			match(SPACE);
			setState(107);
			match(T__17);
			setState(108);
			match(NEWLINE);
			setState(109);
			match(NEWLINE);
			setState(110);
			drones();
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
	public static class DronesContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public DroneContext drone() {
			return getRuleContext(DroneContext.class,0);
		}
		public DroneListContext droneList() {
			return getRuleContext(DroneListContext.class,0);
		}
		public FiguresContext figures() {
			return getRuleContext(FiguresContext.class,0);
		}
		public DronesContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drones; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterDrones(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitDrones(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitDrones(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DronesContext drones() throws RecognitionException {
		DronesContext _localctx = new DronesContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_drones);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(112);
			match(T__18);
			setState(113);
			match(NEWLINE);
			setState(114);
			drone(0);
			setState(115);
			match(NEWLINE);
			setState(116);
			droneList();
			setState(117);
			figures();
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
	public static class DroneListContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public DroneListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_droneList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterDroneList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitDroneList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitDroneList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneListContext droneList() throws RecognitionException {
		DroneListContext _localctx = new DroneListContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_droneList);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(119);
			match(T__19);
			setState(120);
			match(NEWLINE);
			setState(121);
			match(NEWLINE);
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
	public static class DroneContext extends ParserRuleContext {
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<TerminalNode> SPACE() { return getTokens(ShowProposalEvalParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(ShowProposalEvalParser.SPACE, i);
		}
		public TerminalNode SEPARATOR() { return getToken(ShowProposalEvalParser.SEPARATOR, 0); }
		public List<DroneContext> drone() {
			return getRuleContexts(DroneContext.class);
		}
		public DroneContext drone(int i) {
			return getRuleContext(DroneContext.class,i);
		}
		public TerminalNode NEWLINE() { return getToken(ShowProposalEvalParser.NEWLINE, 0); }
		public DroneContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drone; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterDrone(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitDrone(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitDrone(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DroneContext drone() throws RecognitionException {
		return drone(0);
	}

	private DroneContext drone(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		DroneContext _localctx = new DroneContext(_ctx, _parentState);
		DroneContext _prevctx = _localctx;
		int _startState = 14;
		enterRecursionRule(_localctx, 14, RULE_drone, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(124);
			attribute();
			setState(125);
			match(SPACE);
			setState(126);
			match(SEPARATOR);
			setState(127);
			match(SPACE);
			setState(128);
			attribute();
			setState(129);
			match(SPACE);
			setState(130);
			match(T__20);
			}
			_ctx.stop = _input.LT(-1);
			setState(137);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new DroneContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_drone);
					setState(132);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(133);
					match(NEWLINE);
					setState(134);
					drone(3);
					}
					} 
				}
				setState(139);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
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
	public static class FiguresContext extends ParserRuleContext {
		public List<TerminalNode> NEWLINE() { return getTokens(ShowProposalEvalParser.NEWLINE); }
		public TerminalNode NEWLINE(int i) {
			return getToken(ShowProposalEvalParser.NEWLINE, i);
		}
		public FigureContext figure() {
			return getRuleContext(FigureContext.class,0);
		}
		public FigureListContext figureList() {
			return getRuleContext(FigureListContext.class,0);
		}
		public FiguresContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figures; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterFigures(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitFigures(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitFigures(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FiguresContext figures() throws RecognitionException {
		FiguresContext _localctx = new FiguresContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_figures);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(140);
			match(T__21);
			setState(141);
			match(NEWLINE);
			setState(142);
			figure(0);
			setState(143);
			match(NEWLINE);
			setState(144);
			figureList();
			setState(148);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEWLINE) {
				{
				{
				setState(145);
				match(NEWLINE);
				}
				}
				setState(150);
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
	public static class FigureListContext extends ParserRuleContext {
		public FigureListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figureList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterFigureList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitFigureList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitFigureList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureListContext figureList() throws RecognitionException {
		FigureListContext _localctx = new FigureListContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_figureList);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(151);
			match(T__19);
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
	public static class FigureContext extends ParserRuleContext {
		public List<AttributeContext> attribute() {
			return getRuleContexts(AttributeContext.class);
		}
		public AttributeContext attribute(int i) {
			return getRuleContext(AttributeContext.class,i);
		}
		public List<TerminalNode> SPACE() { return getTokens(ShowProposalEvalParser.SPACE); }
		public TerminalNode SPACE(int i) {
			return getToken(ShowProposalEvalParser.SPACE, i);
		}
		public TerminalNode SEPARATOR() { return getToken(ShowProposalEvalParser.SEPARATOR, 0); }
		public List<FigureContext> figure() {
			return getRuleContexts(FigureContext.class);
		}
		public FigureContext figure(int i) {
			return getRuleContext(FigureContext.class,i);
		}
		public TerminalNode NEWLINE() { return getToken(ShowProposalEvalParser.NEWLINE, 0); }
		public FigureContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_figure; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterFigure(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitFigure(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitFigure(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FigureContext figure() throws RecognitionException {
		return figure(0);
	}

	private FigureContext figure(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		FigureContext _localctx = new FigureContext(_ctx, _parentState);
		FigureContext _prevctx = _localctx;
		int _startState = 20;
		enterRecursionRule(_localctx, 20, RULE_figure, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(154);
			attribute();
			setState(155);
			match(SPACE);
			setState(156);
			match(SEPARATOR);
			setState(157);
			match(SPACE);
			setState(158);
			attribute();
			}
			_ctx.stop = _input.LT(-1);
			setState(165);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new FigureContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_figure);
					setState(160);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(161);
					match(NEWLINE);
					setState(162);
					figure(3);
					}
					} 
				}
				setState(167);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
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
	public static class AttributeContext extends ParserRuleContext {
		public TerminalNode ATTRIBUTE() { return getToken(ShowProposalEvalParser.ATTRIBUTE, 0); }
		public AttributeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attribute; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).enterAttribute(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ShowProposalEvalListener ) ((ShowProposalEvalListener)listener).exitAttribute(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ShowProposalEvalVisitor ) return ((ShowProposalEvalVisitor<? extends T>)visitor).visitAttribute(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttributeContext attribute() throws RecognitionException {
		AttributeContext _localctx = new AttributeContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_attribute);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(168);
			match(ATTRIBUTE);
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
		case 7:
			return drone_sempred((DroneContext)_localctx, predIndex);
		case 10:
			return figure_sempred((FigureContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean drone_sempred(DroneContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean figure_sempred(FigureContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u001a\u00ab\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u0088\b\u0007\n\u0007"+
		"\f\u0007\u008b\t\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b"+
		"\u0005\b\u0093\b\b\n\b\f\b\u0096\t\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0005\n\u00a4"+
		"\b\n\n\n\f\n\u00a7\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0000\u0002"+
		"\u000e\u0014\f\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0000\u0000\u00a1\u0000\u0018\u0001\u0000\u0000\u0000\u0002%\u0001\u0000"+
		"\u0000\u0000\u00045\u0001\u0000\u0000\u0000\u0006F\u0001\u0000\u0000\u0000"+
		"\bV\u0001\u0000\u0000\u0000\np\u0001\u0000\u0000\u0000\fw\u0001\u0000"+
		"\u0000\u0000\u000e{\u0001\u0000\u0000\u0000\u0010\u008c\u0001\u0000\u0000"+
		"\u0000\u0012\u0097\u0001\u0000\u0000\u0000\u0014\u0099\u0001\u0000\u0000"+
		"\u0000\u0016\u00a8\u0001\u0000\u0000\u0000\u0018\u0019\u0005\u0001\u0000"+
		"\u0000\u0019\u001a\u0005\u0018\u0000\u0000\u001a\u001b\u0003\u0016\u000b"+
		"\u0000\u001b\u001c\u0005\u0018\u0000\u0000\u001c\u001d\u0003\u0016\u000b"+
		"\u0000\u001d\u001e\u0005\u0018\u0000\u0000\u001e\u001f\u0003\u0016\u000b"+
		"\u0000\u001f \u0005\u0018\u0000\u0000 !\u0003\u0016\u000b\u0000!\"\u0005"+
		"\u0018\u0000\u0000\"#\u0005\u0018\u0000\u0000#$\u0003\u0002\u0001\u0000"+
		"$\u0001\u0001\u0000\u0000\u0000%&\u0005\u0002\u0000\u0000&\'\u0005\u0019"+
		"\u0000\u0000\'(\u0003\u0016\u000b\u0000()\u0005\u0019\u0000\u0000)*\u0005"+
		"\u0003\u0000\u0000*+\u0005\u0019\u0000\u0000+,\u0003\u0016\u000b\u0000"+
		",-\u0005\u0018\u0000\u0000-.\u0005\u0004\u0000\u0000./\u0005\u0018\u0000"+
		"\u0000/0\u0005\u0018\u0000\u000001\u0003\u0004\u0002\u000012\u0005\u0018"+
		"\u0000\u000023\u0005\u0018\u0000\u000034\u0003\u0006\u0003\u00004\u0003"+
		"\u0001\u0000\u0000\u000056\u0003\u0016\u000b\u000067\u0005\u0019\u0000"+
		"\u000078\u0005\u0005\u0000\u000089\u0005\u0018\u0000\u00009:\u0005\u0006"+
		"\u0000\u0000:;\u0005\u0019\u0000\u0000;<\u0003\u0016\u000b\u0000<=\u0005"+
		"\u0019\u0000\u0000=>\u0005\u0007\u0000\u0000>?\u0005\u0018\u0000\u0000"+
		"?@\u0005\u0018\u0000\u0000@A\u0005\b\u0000\u0000AB\u0005\u0019\u0000\u0000"+
		"BC\u0003\u0016\u000b\u0000CD\u0005\u0019\u0000\u0000DE\u0005\t\u0000\u0000"+
		"E\u0005\u0001\u0000\u0000\u0000FG\u0005\n\u0000\u0000GH\u0005\u0018\u0000"+
		"\u0000HI\u0005\u0018\u0000\u0000IJ\u0005\u000b\u0000\u0000JK\u0005\u0018"+
		"\u0000\u0000KL\u0005\u0018\u0000\u0000LM\u0003\u0016\u000b\u0000MN\u0005"+
		"\u0018\u0000\u0000NO\u0005\f\u0000\u0000OP\u0005\u0018\u0000\u0000PQ\u0005"+
		"\u0018\u0000\u0000QR\u0003\u0016\u000b\u0000RS\u0005\u0018\u0000\u0000"+
		"ST\u0005\u0018\u0000\u0000TU\u0003\b\u0004\u0000U\u0007\u0001\u0000\u0000"+
		"\u0000VW\u0005\r\u0000\u0000WX\u0005\u0019\u0000\u0000XY\u0003\u0016\u000b"+
		"\u0000YZ\u0005\u0018\u0000\u0000Z[\u0005\u0018\u0000\u0000[\\\u0005\u000e"+
		"\u0000\u0000\\]\u0005\u0019\u0000\u0000]^\u0003\u0016\u000b\u0000^_\u0005"+
		"\u0018\u0000\u0000_`\u0005\u000f\u0000\u0000`a\u0005\u0019\u0000\u0000"+
		"ab\u0003\u0016\u000b\u0000bc\u0005\u0018\u0000\u0000cd\u0005\u0010\u0000"+
		"\u0000de\u0005\u0019\u0000\u0000ef\u0003\u0016\u000b\u0000fg\u0005\u0018"+
		"\u0000\u0000gh\u0005\u0011\u0000\u0000hi\u0005\u0019\u0000\u0000ij\u0003"+
		"\u0016\u000b\u0000jk\u0005\u0019\u0000\u0000kl\u0005\u0012\u0000\u0000"+
		"lm\u0005\u0018\u0000\u0000mn\u0005\u0018\u0000\u0000no\u0003\n\u0005\u0000"+
		"o\t\u0001\u0000\u0000\u0000pq\u0005\u0013\u0000\u0000qr\u0005\u0018\u0000"+
		"\u0000rs\u0003\u000e\u0007\u0000st\u0005\u0018\u0000\u0000tu\u0003\f\u0006"+
		"\u0000uv\u0003\u0010\b\u0000v\u000b\u0001\u0000\u0000\u0000wx\u0005\u0014"+
		"\u0000\u0000xy\u0005\u0018\u0000\u0000yz\u0005\u0018\u0000\u0000z\r\u0001"+
		"\u0000\u0000\u0000{|\u0006\u0007\uffff\uffff\u0000|}\u0003\u0016\u000b"+
		"\u0000}~\u0005\u0019\u0000\u0000~\u007f\u0005\u001a\u0000\u0000\u007f"+
		"\u0080\u0005\u0019\u0000\u0000\u0080\u0081\u0003\u0016\u000b\u0000\u0081"+
		"\u0082\u0005\u0019\u0000\u0000\u0082\u0083\u0005\u0015\u0000\u0000\u0083"+
		"\u0089\u0001\u0000\u0000\u0000\u0084\u0085\n\u0002\u0000\u0000\u0085\u0086"+
		"\u0005\u0018\u0000\u0000\u0086\u0088\u0003\u000e\u0007\u0003\u0087\u0084"+
		"\u0001\u0000\u0000\u0000\u0088\u008b\u0001\u0000\u0000\u0000\u0089\u0087"+
		"\u0001\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000\u0000\u008a\u000f"+
		"\u0001\u0000\u0000\u0000\u008b\u0089\u0001\u0000\u0000\u0000\u008c\u008d"+
		"\u0005\u0016\u0000\u0000\u008d\u008e\u0005\u0018\u0000\u0000\u008e\u008f"+
		"\u0003\u0014\n\u0000\u008f\u0090\u0005\u0018\u0000\u0000\u0090\u0094\u0003"+
		"\u0012\t\u0000\u0091\u0093\u0005\u0018\u0000\u0000\u0092\u0091\u0001\u0000"+
		"\u0000\u0000\u0093\u0096\u0001\u0000\u0000\u0000\u0094\u0092\u0001\u0000"+
		"\u0000\u0000\u0094\u0095\u0001\u0000\u0000\u0000\u0095\u0011\u0001\u0000"+
		"\u0000\u0000\u0096\u0094\u0001\u0000\u0000\u0000\u0097\u0098\u0005\u0014"+
		"\u0000\u0000\u0098\u0013\u0001\u0000\u0000\u0000\u0099\u009a\u0006\n\uffff"+
		"\uffff\u0000\u009a\u009b\u0003\u0016\u000b\u0000\u009b\u009c\u0005\u0019"+
		"\u0000\u0000\u009c\u009d\u0005\u001a\u0000\u0000\u009d\u009e\u0005\u0019"+
		"\u0000\u0000\u009e\u009f\u0003\u0016\u000b\u0000\u009f\u00a5\u0001\u0000"+
		"\u0000\u0000\u00a0\u00a1\n\u0002\u0000\u0000\u00a1\u00a2\u0005\u0018\u0000"+
		"\u0000\u00a2\u00a4\u0003\u0014\n\u0003\u00a3\u00a0\u0001\u0000\u0000\u0000"+
		"\u00a4\u00a7\u0001\u0000\u0000\u0000\u00a5\u00a3\u0001\u0000\u0000\u0000"+
		"\u00a5\u00a6\u0001\u0000\u0000\u0000\u00a6\u0015\u0001\u0000\u0000\u0000"+
		"\u00a7\u00a5\u0001\u0000\u0000\u0000\u00a8\u00a9\u0005\u0017\u0000\u0000"+
		"\u00a9\u0017\u0001\u0000\u0000\u0000\u0003\u0089\u0094\u00a5";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}