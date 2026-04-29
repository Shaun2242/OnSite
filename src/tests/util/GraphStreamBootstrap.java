package tests.util;

public class GraphStreamBootstrap {

    static {
        System.setProperty("org.graphstream.ui", "swing");
        System.setProperty("gs.ui.renderer", "org.graphstream.ui.j2dviewer.J2DGraphRenderer");
    }

    public static void init() {
        // triggers static load
    }
}