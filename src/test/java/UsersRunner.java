import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import org.apache.commons.io.FileUtils;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


//class UsersRunner {
//
//    @Karate.Test
//    Karate testUsers() {
//        return Karate.run("users").relativeTo(getClass());
//    }
//
//}


class TestRunner {

    @Test
    void testAll() {
        // 1. Definir dónde están los reportes
        String karateOutputPath = "target/surefire-reports";

        // 2. Ejecutar los tests (Esto busca todos los archivos .feature)
        Results results = Runner.path("src/test/java/examples/users") // Reemplaza con tu ruta
                .outputCucumberJson(true)
                .parallel(1);

        // 3. Generar el reporte de Cucumber
        generateReport(results.getReportDir());

        // 4. Validar resultados para que el build falle si un test falla
        assertEquals(0, results.getFailCount(), results.getErrorMessages());
    }

    public static void generateReport(String karateOutputPath) {
        Collection<File> jsonFiles = FileUtils.listFiles(new File(karateOutputPath), new String[] {"json"}, true);
        List<String> jsonPaths = new ArrayList<>(jsonFiles.size());
        jsonFiles.forEach(file -> jsonPaths.add(file.getAbsolutePath()));

        Configuration config = new Configuration(new File("target"), "mi-proyecto-api");
        ReportBuilder reportBuilder = new ReportBuilder(jsonPaths, config);
        reportBuilder.generateReports();
    }
}