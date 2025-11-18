package javalibs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Program {
    static final Logger logger = LoggerFactory.getLogger(Program.class);
    public  static void main(String[] args) {
        logger.atInfo().log("org.dojo:javalibs - Exploring Java Libraries.");
        logger.atInfo().log("Running program '{}' on Java VM version {} in path '{}'", Program.class.getCanonicalName(), Runtime.version().feature(), System.getProperty("java.home"));


        //      ┏━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┓
        //      ┃                          DEMOS                           ┃
        //      ┗━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━┛

        Demos.luDecompositionDemo(10, 10);
    }
}
