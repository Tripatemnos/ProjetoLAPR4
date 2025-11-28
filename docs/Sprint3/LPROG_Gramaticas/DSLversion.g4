grammar DSLversion;
// Parser Rules
program
    : header statementList EOF
    ;

header
    : 'DSL' 'version' VERSION_NUMBER SEMICOLON
    ;

actions
    : declaration
    | assignment
    | methods
    | groups
    | pause
    ;

declaration
    : simpleAction
    | declarationWithAssignment
    | constructorDeclaration
    ;

simpleAction
    : type IDENTIFIER SEMICOLON
    ;

declarationWithAssignment
    : type IDENTIFIER EQUALS expression SEMICOLON
    ;

constructorDeclaration
    : type IDENTIFIER LPAREN arguments RPAREN SEMICOLON
    ;

assignment
    : IDENTIFIER EQUALS expression SEMICOLON
    ;

methods
    : objectMethod
    | bareMethod
    ;

objectMethod
    : IDENTIFIER DOT method LPAREN arguments RPAREN SEMICOLON
    ;

bareMethod
    : IDENTIFIER DOT 'lightsOff' SEMICOLON
    ;

afterBlock
    :  'after' (groupBlock|statementList) 'endafter'
    ;

beforeBlock:
    | 'before' (groupBlock|statementList) 'endbefore';

groupBlock
    : 'group' statementList 'endgroup'
    ;

groups
    : beforeBlock? groupBlock afterBlock?;


statementList
    : actions*
    ;

pause
    : 'pause' LPAREN expression RPAREN SEMICOLON
    ;

type
    : 'DroneType'
    | 'Position'
    | 'Velocity'
    | 'Distance'
    | 'Line'
    | 'Rectangle'
    | 'Circle'
    | 'Circumference'
    ;

expression
    : primaryExpression                           #atomic
    | left=expression PLUS right=expression       #plusExpression
    | left=expression MINUS right=expression      #minExpression
    | left=expression MULTIPLY right=expression   #multExpression
    | left=expression DIVIDE right=expression     #divExpression
    | MINUS primaryExpression                     #negateExpression
    | PLUS primaryExpression                      #nullExpression
    | primaryExpression '++'                      #incExpression
    | primaryExpression '--'                      #decExpression
    ;
primaryExpression
    : NUMBER                                                               #expressionNumber
    | PI                                                                   #expressionPI
    | COLOR                                                                #expressionColor
    | IDENTIFIER                                                           #expressionIdentifier
    | LPAREN x=expression COMMA y=expression COMMA z=expression RPAREN     #expressionTuple
    | LPAREN expression RPAREN                                             #expressionPrimary
    ;

method
    : 'lightsOn'
    | 'move'
    | 'rotate'
    ;

arguments
    : expression COMMA arguments  #expressionArgument
    | expression                  #atomicArgument
    |                             #noArgs
    ;

// Lexer Rules
VERSION_NUMBER
    : DIGIT+ '.' DIGIT+ '.' DIGIT+
    ;

COLOR
    : 'RED'
    | 'GREEN'
    | 'BLUE'
    | 'YELLOW'
    | 'CYAN'
    | 'MAGENTA'
    | 'WHITE'
    ;

PI  : 'PI' ;

NUMBER
    : DIGIT+ ('.' DIGIT+)?
    | '.' DIGIT+
    ;

IDENTIFIER
    : LETTER (LETTER | DIGIT | '_')*
    ;

// Fragment rules for building other tokens
fragment LETTER
    : [a-zA-Z]
    ;

fragment DIGIT
    : [0-9]
    ;

// Whitespace and comments
WS
    : [ \t\r\n]+ -> skip
    ;

LINE_COMMENT
    : '//' ~[\r\n]* -> skip
    ;

BLOCK_COMMENT
    : '/*' .*? '*/' -> skip
    ;

// Operators and punctuation
LPAREN : '(' ;
RPAREN : ')' ;
LBRACE : '{' ;
RBRACE : '}' ;
SEMICOLON : ';' ;
COMMA : ',' ;
DOT : '.' ;
EQUALS : '=' ;
PLUS : '+' ;
MINUS : '-' ;
MULTIPLY : '*' ;
DIVIDE : '/' ;