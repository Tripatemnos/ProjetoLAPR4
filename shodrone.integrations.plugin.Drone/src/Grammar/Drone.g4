grammar Drone;

// Entry point
program
    : versionHeader NEWLINE*
      TYPES NEWLINE*
      typeDescription+
      VARIABLES NEWLINE*
      variableDeclaration+
      INSTRUCTIONS NEWLINE*
      instruction+ EOF
    ;

// Version header: e.g., DroneOne programming language version 0.86
versionHeader
    : IDENTIFIER PROGRAMMING LANGUAGE VERSION versionNumber NEWLINE*
    ;
versionNumber
    : FLOAT
    ;

// Section keywords
TYPES           : 'Types';
VARIABLES       : 'Variables';
INSTRUCTIONS    : 'Instructions';
PROGRAMMING     : 'programming';
LANGUAGE        : 'language';
VERSION         : 'version';

// Type descriptions
// e.g., Position - description
// The dash is matched via DASH token

typeDescription :
    TYPE_NAME DASH description NEWLINE*
    ;
description
    : (('\r' | '\n') )+
    ;

// Variable declarations
variableDeclaration
    : TYPE_NAME IDENTIFIER ASSIGN expression SEMICOLON NEWLINE*
    | LT TYPE_NAME GT LT IDENTIFIER GT ASSIGN expression SEMICOLON NEWLINE*
    ;

// Instructions
instruction
    : TAKEOFF LPAREN expression COMMA expression RPAREN SEMICOLON NEWLINE*
    | LAND LPAREN expression RPAREN SEMICOLON NEWLINE*
    | MOVE LPAREN expression COMMA expression RPAREN SEMICOLON NEWLINE*
    | MOVE LPAREN expression COMMA expression COMMA expression RPAREN SEMICOLON NEWLINE*
    | MOVEPATH LPAREN arrayOfPoints COMMA expression RPAREN SEMICOLON NEWLINE*
    | MOVECIRCLE LPAREN expression COMMA expression COMMA expression RPAREN SEMICOLON NEWLINE*
    | MOVECIRCLE LPAREN expression COMMA expression RPAREN SEMICOLON NEWLINE*
    | HOOVER LPAREN expression RPAREN SEMICOLON NEWLINE*
    | LIGHTSON LPAREN expression? RPAREN SEMICOLON NEWLINE*
    | LIGHTSOFF LPAREN RPAREN SEMICOLON NEWLINE*
    | BLINK LPAREN expression RPAREN SEMICOLON NEWLINE*
    ;

// Expressions
expression
    : arithmetic
    ;

arithmetic
    : term ((ADD | DASH) term)*
    ;

term
    : factor ((MUL | DIV) factor)*
    ;

factor
    : number
    | PI                        // constant
    | IDENTIFIER                // variable reference
    | point                     // inline point/vector
    | arrayOfPoints             // array of positions
    | LPAREN expression RPAREN  // grouped expression
    ;

// Complex structures
point
    : LPAREN FLOAT COMMA FLOAT COMMA FLOAT RPAREN
    ;
arrayOfPoints
    : LPAREN LPAREN point (COMMA point)* RPAREN RPAREN
    ;

// Numbers: integer or float
number
    : FLOAT
    | INTEGER
    ;

// Lexer rules
PI          : 'PI';
TYPE_NAME   : 'Position'
            | 'Point'
            | 'Vector'
            | 'LinearVelocity'
            | 'AngularVelocity'
            | 'Distance'
            | 'Time'
            ;
IDENTIFIER  : [a-zA-Z_] [a-zA-Z0-9_]*;
FLOAT       : [0-9]+ '.' [0-9]+;
INTEGER     : [0-9]+;

// Keywords
TAKEOFF     : 'takeOff';
LAND        : 'land';
MOVE        : 'move';
MOVEPATH    : 'movePath';
MOVECIRCLE  : 'moveCircle';
HOOVER      : 'hoover';
LIGHTSON    : 'lightsOn';
LIGHTSOFF   : 'lightsOff';
BLINK       : 'blink';

// Symbols
DOT         : '.';
COMMA       : ',';
SEMICOLON   : ';';
LPAREN      : '(';
RPAREN      : ')';
ASSIGN      : '=';
ADD         : '+';
DASH        : '-';
MUL         : '*';
DIV         : '/';
LT          : '<';
GT          : '>';

NEWLINE     : [\r\n]+;
WS          : [ \t]+ -> skip;
