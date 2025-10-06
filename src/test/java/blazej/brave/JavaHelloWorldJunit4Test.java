package blazej.brave;

import org.junit.Test;

import static org.junit.Assert.*;

public class JavaHelloWorldJunit4Test {

    @Test
    public void getHello() {
        JavaHelloWorld javaHelloWorld = new JavaHelloWorld();

        assertEquals("Hello World", javaHelloWorld.getHello());
    }
}