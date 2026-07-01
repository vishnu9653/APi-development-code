package psa.in.service;

import psa.in.dto.EmployeeResponseDto;
import psa.in.dto.EmployeeDto;

public interface EmployeeService {
    public EmployeeDto addEmployee(EmployeeDto employeeDto);

    public EmployeeDto findEmployeeById(long id);

    public EmployeeResponseDto getAllEmployee(int pageNo, int pageSize, String sortBy, String sortDir);

    public EmployeeDto deleteEmployee(long is);


}
