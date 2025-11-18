package javalibs.jblas;

import javalibs.Demos;
import org.jblas.Decompose;
import org.jblas.DoubleMatrix;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class Decompositions {
    static final Logger logger = LoggerFactory.getLogger(Decompositions.class);

    public Optional<Decompose.LUDecomposition<DoubleMatrix>> luRandom(int rows, int cols) {
        var matrix = DoubleMatrix.randn(rows, cols);
        Decompose.LUDecomposition<DoubleMatrix> result;
        try {
            result = Decompose.lu(matrix);
        } catch (RuntimeException ex) {
            logger.atError().log("Fatal error {} occurred while generating LU Random Matrix.", ex.getClass().getCanonicalName());
            throw ex;
        }
        return Optional.of(result);
    }
}
