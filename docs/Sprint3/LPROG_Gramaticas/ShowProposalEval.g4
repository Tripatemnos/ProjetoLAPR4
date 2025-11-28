grammar ShowProposalEval;


// Parser rules
program: 'Dear,' NEWLINE attribute NEWLINE attribute NEWLINE attribute NEWLINE attribute NEWLINE NEWLINE header;

header: 'Reference' SPACE attribute SPACE '/' SPACE attribute NEWLINE 'Show Proposal' NEWLINE NEWLINE email_body NEWLINE NEWLINE attatchements;
email_body: attribute SPACE 'is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.' NEWLINE
'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link'  SPACE attribute SPACE 'there is a video with a simulation of the proposed show.'
NEWLINE NEWLINE 'With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of' SPACE attribute SPACE 'for the show. Detailed show data is presented in the attachment.';

attatchements: 'Looking forward to hearing from you soon.'  NEWLINE NEWLINE 'Best regards,' NEWLINE NEWLINE attribute NEWLINE 'CRM Manager' NEWLINE NEWLINE  attribute NEWLINE NEWLINE attachements;


attachements:'Attachment – Show Details' SPACE attribute NEWLINE NEWLINE 'Location –' SPACE attribute NEWLINE 'Date –' SPACE attribute NEWLINE 'Time –' SPACE attribute NEWLINE 'Duration –' SPACE attribute SPACE 'minutes' NEWLINE NEWLINE drones;

drones: '#List of used drones' NEWLINE drone NEWLINE droneList figures;

droneList: '...'  NEWLINE NEWLINE;
drone: drone NEWLINE drone | attribute SPACE SEPARATOR SPACE attribute SPACE 'units.';



figures: '#List of figures' NEWLINE figure NEWLINE figureList NEWLINE*;

figureList: '...';

figure: figure NEWLINE figure | attribute SPACE SEPARATOR SPACE attribute;

attribute: ATTRIBUTE;



ATTRIBUTE : LEFT_BRACKET NAME RIGHT_BRACKET;
fragment LEFT_BRACKET: '[';
fragment RIGHT_BRACKET:']';
fragment NAME: [a-zA-Z0-9 ]+;

NEWLINE : '\n' | '\r\n';
SPACE: ' ';

SEPARATOR: [-–—] ;