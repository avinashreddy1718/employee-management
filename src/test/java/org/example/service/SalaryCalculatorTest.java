
package org.example.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doReturn;

@ExtendWith(MockitoExtension.class)
class SalaryCalculatorTest {

    @Spy
    private SalaryCalculator salaryCalculator;

    @Test
    void testCalculateSalary() {
        double result = salaryCalculator.calculateSalary(50000);
        assertEquals(55000, result);
    }

    @Test
    void testSpyWithDoReturn() {
        doReturn(70000.0)
                .when(salaryCalculator)
                .calculateSalary(50000);

        double result = salaryCalculator.calculateSalary(50000);
        assertEquals(70000, result);
    }
    @ParameterizedTest
    @CsvSource({
            "50000, 55000",
            "60000, 65000",
            "70000, 75000"
    })
    void testCalculateSalaryWithMultipleInputs(double input, double expected) {

        double result = salaryCalculator.calculateSalary(input);

        assertEquals(expected, result);
    }
}
