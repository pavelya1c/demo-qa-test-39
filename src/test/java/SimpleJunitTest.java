import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.*;

public class SimpleJunitTest {





    int result;

    @BeforeAll
    static void beforeAll() {
        System.out.println("\n###  beforeAll()\n");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("###  afterAll()\n");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("###   Before each()");
        result = getResult();
    }

    @AfterEach
    void afterEach() {
        System.out.println("###   After each()\n");
        result = 0;
    }

    private int getResult() {
        return 3;
    }

    @Test
    void firstTest() {
        int result = getResult();
        System.out.println("###    FirstTest()");
        Assertions.assertTrue(result > 2);
    }



    @Test
    void secondTest() {
        System.out.println("###    SecondTest()");
        Assertions.assertTrue(result > 1);
    }

    @Test
    void thirdTest() {
        System.out.println("###    ThirdTest()");
        Assertions.assertTrue(result > 2);


    }
}

