grammar Drone;

program
    : version_stmt type_section LBRACE statement* RBRACE EOF
    ;

version_stmt
    : 'DroneOne programming language version' float_val
    ;

type_section
    : 'Types' LBRACE type_description* RBRACE
    ;

type_description
    : type_spec '-' description
    ;

description
    : DESCRIPTION_TEXT
    ;

statement
    : declaration_stmt
    | command_stmt
    ;

declaration_stmt
    : type_spec ID ASSIGN expression SEMI
    ;

type_spec
    : 'Position'
    | 'Vector'
    | 'LinearVelocity'
    | 'AngularVelocity'
    | 'Distance'
    | 'Time'
    ;

command_stmt
    : ID LPAREN (arguments)? RPAREN SEMI
    ;

arguments
    : expression (COMMA expression)*
    ;

expression
    : literal_value
    | ID
    | coordinate_literal
    | array_of_positions
    | LPAREN expression RPAREN
    | expression op=OPERATOR expression
    ;

array_of_positions
    : LPAREN coordinate_literal (COMMA coordinate_literal)* RPAREN
    ;

coordinate_literal
    : LPAREN term COMMA term COMMA term RPAREN
    ;

term
    : literal_value
    | ID
    ;

literal_value
    : float_val unit?
    | int_val unit?
    | 'PI'
    ;

unit
    : 'm'
    | 'ms'
    | 'rad/s'
    | 'm/s'
    ;

float_val
    : int_val DOT int_val
    | DOT int_val
    ;

int_val
    : INT
    ;

ID : [a-zA-Z][a-zA-Z0-9]* ;
INT : [0-9]+ ;
DOT : '.' ;
ASSIGN : '=' ;
SEMI : ';' ;
COMMA : ',' ;
LPAREN : '(' ;
RPAREN : ')' ;
LBRACE : '{' ;
RBRACE : '}' ;

DESCRIPTION_TEXT : [a-zA-Z0-9 ,/]+ ;

OPERATOR : '+' | '-' | '*' | '/' ;

WS : [ \t\r\n]+ -> skip ;
