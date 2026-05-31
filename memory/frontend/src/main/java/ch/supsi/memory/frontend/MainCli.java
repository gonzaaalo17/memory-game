package ch.supsi.memory.frontend;

import ch.supsi.memory.frontend.model.AbstractModel;
import ch.supsi.memory.frontend.model.GameModel;
import com.sun.tools.javac.Main;

public class MainCli {

    public static void main(String[] args) {
        MainClassCli mainClassCli = new MainClassCli();
        mainClassCli.process();
    }

}
