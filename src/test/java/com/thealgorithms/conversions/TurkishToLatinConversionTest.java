package com.thealgorithms.conversions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class TurkishToLatinConversionTest {

    @ParameterizedTest
    @CsvSource({
        "'çalışma', 'calisma'", // Turkish to Latin conversion for lowercase // Turkish to Latin con版本 for lowercase
        "'ÇALIŞMA', 'CALISMA'", // Turkish to Latin conversion for uppercase // Turkish to Latin con版本 for uppercase
        "'İSTANBUL', 'ISTANBUL'", // Special case of 'İ' to 'I' // 翻译：Special case of 'İ' to 'I'
        "'istanbul', 'istanbul'", // Special case of 'ı' to 'i' // 翻译：Special case of 'ı' to 'i'
        "'GÜL', 'GUL'", // Special case of 'Ü' to 'U' // 翻译：Special case of 'Ü' to 'U'
        "'gül', 'gul'", // Special case of 'ü' to 'u' // 翻译：Special case of 'ü' to 'u'
        "'ÖĞRENME', 'OGRENME'", // Special case of 'Ö' to 'O' and 'Ğ' to 'G' // 翻译：Special case of 'Ö' to 'O' and 'Ğ' to 'G'
        "'öğrenme', 'ogrenme'", // Special case of 'ö' to 'o' and 'ğ' to 'g' // 翻译：Special case of 'ö' to 'o' and 'ğ' to 'g'
        "'ŞEHIR', 'SEHIR'", // Special case of 'Ş' to 'S' // 翻译：Special case of 'Ş' to 'S'
        "'şehir', 'sehir'", // Special case of 'ş' to 's' // 翻译：Special case of 'ş' to 's'
        "'HELLO', 'HELLO'", // String with no Turkish characters, should remain unchanged // 翻译：String with no Turkish characters, should remain unchanged
        "'Merhaba Dünya!', 'Merhaba Dunya!'", // Mixed Turkish and Latin characters with punctuation // 翻译：Mixed Turkish and Latin characters with punctuation
        "'Çift kişilik yataklı odalar', 'Cift kisilik yatakli odalar'", // Full sentence conversion // Full sentence con版本
        "'', ''" // Empty string case // Empty 字符串 case
    })
    public void
    testConvertTurkishToLatin(String input, String expectedOutput) {
        assertEquals(expectedOutput, TurkishToLatinConversion.convertTurkishToLatin(input));
    }
}
