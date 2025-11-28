package shodrone.Integrations.plugins;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.ParseCancellationException;
import shodrone.Integrations.plugins.dsl.DroneLexer;
import shodrone.Integrations.plugins.dsl.DroneParser;

import java.util.ArrayList;
import java.util.List;

public class DroneValidationPlugin {
    public DroneValidationResult validateTemplate(String code) {
        CharStream input = CharStreams.fromString(code);
        DroneLexer lexer = new DroneLexer(input);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        DroneParser parser = new DroneParser(tokens);

        List<String> errors = new ArrayList<>();
        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                    int line, int charPositionInLine, String msg, RecognitionException e) {
                errors.add("Linha " + line + ":" + charPositionInLine + " " + msg);
            }
        });

        try {
            parser.program();
        } catch (ParseCancellationException e) {
            errors.add("Erro de análise: " + e.getMessage());
        }

        return new DroneValidationResult(errors.isEmpty(), errors);
    }
}