import com.sun.source.util.JavacTask;
import java.nio.file.*;
import java.util.*;
import javax.tools.*;

public class ParseJava {
    public static void main(String[] args) throws Exception {
        JavaCompiler c = ToolProvider.getSystemJavaCompiler();
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        try (StandardJavaFileManager f = c.getStandardFileManager(diagnostics, null, null);
             var paths = Files.walk(Path.of("src"))) {
            var sources = paths.filter(p -> p.toString().endsWith(".java")).toList();
            var task = (JavacTask) c.getTask(null, f, diagnostics,
                    List.of("-proc:none", "-source", "11"), null, f.getJavaFileObjectsFromPaths(sources));
            for (var unit : task.parse()) { /* parse only; Android SDK not available */ }
            boolean failed = false;
            for (var d : diagnostics.getDiagnostics()) {
                if (d.getKind() == Diagnostic.Kind.ERROR) { System.err.println(d); failed = true; }
            }
            if (failed) throw new AssertionError("Java syntax errors");
            System.out.println("PASS: parsed " + sources.size() + " Java source files");
        }
    }
}
