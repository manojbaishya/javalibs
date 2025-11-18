package javalibs;

import javalibs.jblas.Decompositions;
import org.jblas.Decompose;
import org.jblas.DoubleMatrix;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Demos {
    static final Logger logger = LoggerFactory.getLogger(Demos.class);

    public static void luDecompositionDemo(int rows, int cols) {
        logger.atInfo().log("LU decomposition of size {}x{}.", rows, cols);
        var decomposition = new Decompositions();
        var result = decomposition.luRandom(rows, cols);
        Decompose.LUDecomposition<DoubleMatrix> data = result.orElseThrow();
        logger.atInfo().log("LU decomposition of size {}x{} is: {}", rows, cols, data.toString());
    }
}
