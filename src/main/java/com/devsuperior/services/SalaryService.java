package com.devsuperior.services;

import com.devsuperior.entities.Employee;
import org.springframework.stereotype.Service;

@Service
public class SalaryService {

    // FORMA ERRADA
//    TaxService taxService = new TaxService();
//    PensionService pensionService = new PensionService();

    // FORMA CORRETA
    private TaxService taxService;
    private PensionService pensionService;

    public SalaryService(TaxService taxService, PensionService pensionService) {
        this.taxService = taxService;
        this.pensionService = pensionService;
    }

    public double netSalary(Employee employee) {
        return employee.getGrossSalary() - taxService.tax(employee.getGrossSalary())
                - pensionService.discount(employee.getGrossSalary());
    }
}
