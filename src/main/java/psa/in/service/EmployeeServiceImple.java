package psa.in.service;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import psa.in.dto.EmployeeResponseDto;
import psa.in.exception.RecordNotFoundException;
import psa.in.dto.EmployeeDto;
import psa.in.in.entity.Employee;
import psa.in.repository.EmployeeRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImple implements EmployeeService {

    private EmployeeRepository employeeRepo;

    public EmployeeServiceImple(EmployeeRepository employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Override
    public EmployeeDto addEmployee(EmployeeDto employeeDto) {
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeDto, employee);
        if (employeeRepo.existsByEmail(employeeDto.getEmail())) {
            throw new RuntimeException("Email already exist");
        }
        if (employeeRepo.existsByMobile(employeeDto.getMobile())) {
            throw new RuntimeException("Mobile already exist");
        }
        Employee savedEmployee = employeeRepo.save(employee);
        BeanUtils.copyProperties(savedEmployee, employeeDto);
        return employeeDto;
    }

    @Override
    public EmployeeDto findEmployeeById(long id) {
        Optional<Employee> empOp = employeeRepo.findById(id);
        if (empOp.isPresent()) {
            Employee emp = empOp.get();
            EmployeeDto empDto = new EmployeeDto();
            BeanUtils.copyProperties(emp, empDto);
            return empDto;
        } else {
            throw new RecordNotFoundException("No record found");
        }
    }

    @Override
    public EmployeeResponseDto getAllEmployee(int pageNo, int pageSize, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("ASC")
                ? Sort.by(Sort.Direction.ASC, sortBy)
                : Sort.by(Sort.Direction.DESC, sortBy);

        // 🟢 सुधार: तीसरे पैरामीटर में ऊपर बनाया गया 'sort' ऑब्जेक्ट पास किया गया है
        Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
        Page<Employee> pageEmp = employeeRepo.findAll(pageable);

        List<Employee> employees = pageEmp.getContent();
        List<EmployeeDto> empDto = new ArrayList<>();
        for (Employee e : employees) {
            EmployeeDto dto = new EmployeeDto();
            BeanUtils.copyProperties(e, dto);
            empDto.add(dto);
        }

        EmployeeResponseDto response = new EmployeeResponseDto();
        response.setContent(empDto);
        response.setPageNo(pageEmp.getNumber());
        response.setPageSize(pageEmp.getSize());
        response.setTotalElements(pageEmp.getTotalElements());
        response.setTotalPages(pageEmp.getTotalPages());
        response.setLast(pageEmp.isLast());

        return response;
    }

    @Override
    public EmployeeDto deleteEmployee(long id) {
        employeeRepo.deleteById(id);
        return null;
    }
}
