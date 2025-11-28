package eapli.shodrone.dsl.lang.figure;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.TokenStream;
import eapli.shodrone.dsl.autogen.figure.DSLversionLexer;
import eapli.shodrone.dsl.autogen.figure.DSLversionParser;

import java.io.IOException;
import java.nio.file.Path;

public class DslPluginFacade {

    private Path inputPath;
    private Path outputPath;

    public static void main(String[] args) throws ModelingException {
        try {
            DslPluginFacade facade = new DslPluginFacade(Path.of("shodrone.integrations.plugin.dsl/src/main/resources/DSL_Example.txt"), Path.of("./out.drn"));
            facade.validate();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public DslPluginFacade(Path inputPath, Path outputPath) {
        this.inputPath = inputPath;
        this.outputPath = outputPath;
    }


    protected DSLversionParser generateParser() throws IOException {
        DSLversionLexer lexer = new DSLversionLexer(CharStreams.fromPath(inputPath));
        TokenStream tokenStream = new CommonTokenStream(lexer);
        return new DSLversionParser(tokenStream);
    }

    public void validate() throws IOException, ModelingException {
        try {
            DSLversionParser parser = generateParser();
            DSLVisitor visitor = new DSLVisitor();
            visitor.visit(parser.program());
            visitor.metrics();
        } catch (RecognitionException | DSLException e) {
            throw new ModelingException("Could not validate input!", e);
        }
    }

    public void compile() {
    }
}
