package com.hrm.pattern;

import com.hrm.model.Employee;

// GoF Pattern: STRATEGY
// Різні стратегії розрахунку зарплати
public class SalaryStrategy {
    
    // Інтерфейс стратегії розрахунку
    public interface SalaryCalculationStrategy {
        double calculate(Employee employee, int workedDays);
        String getDescription();
    }
    
    // Стандартний розрахунок (погодинна оплата)
    public static class StandardSalaryStrategy implements SalaryCalculationStrategy {
        @Override
        public double calculate(Employee employee, int workedDays) {
            double dailyRate = employee.getSalary() / 22; // ~22 робочих дні на місяць
            return dailyRate * workedDays;
        }
        
        @Override
        public String getDescription() {
            return "Стандартний розрахунок (погодинна)";
        }
    }
    
    // Фіксована ставка
    public static class FixedSalaryStrategy implements SalaryCalculationStrategy {
        @Override
        public double calculate(Employee employee, int workedDays) {
            return employee.getSalary(); // Фіксована сума незалежно від днів
        }
        
        @Override
        public String getDescription() {
            return "Фіксована ставка";
        }
    }
    
    // Розрахунок з бонусами
    public static class BonusSalaryStrategy implements SalaryCalculationStrategy {
        private double bonusPercentage;
        
        public BonusSalaryStrategy(double bonusPercentage) {
            this.bonusPercentage = bonusPercentage;
        }
        
        @Override
        public double calculate(Employee employee, int workedDays) {
            double baseSalary = employee.getSalary();
            double bonus = baseSalary * (bonusPercentage / 100);
            return baseSalary + bonus;
        }
        
        @Override
        public String getDescription() {
            return "З бонусами (" + bonusPercentage + "%)";
        }
    }
    
    // Контекст для використання стратегії
    public static class SalaryCalculator {
        private SalaryCalculationStrategy strategy;
        
        public SalaryCalculator(SalaryCalculationStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void setStrategy(SalaryCalculationStrategy strategy) {
            this.strategy = strategy;
        }
        
        public double calculateSalary(Employee employee, int workedDays) {
            double grossSalary = strategy.calculate(employee, workedDays);
            // Віднімаємо податок
            double taxRate = AppConfig.getInstance().getTaxRate();
            return grossSalary * (1 - taxRate);
        }
        
        public String getStrategyDescription() {
            return strategy.getDescription();
        }
    }
}
