import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {

    private StringUtils stringUtils;

    @BeforeEach
    void SetUp(){
        stringUtils = new StringUtils();
    }

    //Задание 2
    @ParameterizedTest
    @DisplayName("Проверка на палиндром")
    @ValueSource(strings = {"RaceCar", "level", ""})
    void isItPalindromTest(String input){
        assertTrue(stringUtils.isPalindrom(input));
    }

    @ParameterizedTest
    @NullSource
    void returnFalseForNull(String input){
        assertFalse(stringUtils.isPalindrom(input));
    }

    @ParameterizedTest
    @EmptySource
    void returnTrueForEmptyString(String input){
        assertTrue(stringUtils.isPalindrom(input));
    }

    @ParameterizedTest
    @ValueSource(strings = {"hello", "cat", "true"})
    void returnFalseNotPalindromsString(String input){
        assertFalse(stringUtils.isPalindrom(input));
    }

    //Задание 3

    @ParameterizedTest
    @CsvSource({
            "hello, 2",
            "AEIOU, 5",
            "fallTest, 2",
            "success, 2"
    })
    void returnCountVowelsSuccessfulTest(String input, int expected){
        assertEquals(expected, stringUtils.countVowels(input));
    }

    @ParameterizedTest
    @CsvSource({
            "xyz, 0",
            "rtgh, 0",
            "qwrt, 0"
    })
    void returnCountZeroVowelsTest(String input, int expected){
        assertEquals(expected, stringUtils.countVowels(input));
    }

    @ParameterizedTest
    @NullSource
    void returnZeroForNull(String input){
        assertEquals(0, stringUtils.countVowels(input));
    }

    @ParameterizedTest
    @EmptySource
    void returnZeroForEmptyString(String input){
        assertEquals(0, stringUtils.countVowels(input));
    }

    //фикс
}
