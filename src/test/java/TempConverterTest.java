import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TempConverterTest {
    @Test
    void checkConvertToFarenheit(){
        //Arrange
        TempConverter calc = new TempConverter();
        assertEquals(32,calc.convertToFareneheit(0));
    }

}