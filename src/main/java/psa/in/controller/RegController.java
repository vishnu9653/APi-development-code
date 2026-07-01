package psa.in.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import psa.in.dto.EmployeeResponseDto;
import psa.in.in.dto.APIResponse;
import psa.in.dto.EmployeeDto;

import psa.in.service.EmployeeService;

@RestController
@RequestMapping("/api/s1/employee")
public class RegController {
    private EmployeeService employeeService;


    public RegController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/add")
    public ResponseEntity<APIResponse> addEmployee(
            @Valid @RequestBody EmployeeDto employeeDto,
            BindingResult result
    ) {
        EmployeeDto employee = employeeService.addEmployee(employeeDto);

        if (result.hasErrors()) {
            APIResponse<String> response = new APIResponse<>();
            String message = result.getFieldError().getDefaultMessage();
            response.setData(message);
            response.setStatus(500);
            response.setMessage("error");
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        APIResponse<EmployeeDto> response = new APIResponse<>();
        if (employee != null) {
            response.setMessage("created");
            response.setStatus(201);
            response.setData(employee);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } else {
            response.setMessage("Something went wrong");
            response.setStatus(500);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<EmployeeDto>> findEmployeeById(@PathVariable long id) {
        EmployeeDto empD = employeeService.findEmployeeById(id);
        APIResponse<EmployeeDto> response = new APIResponse<>();
        response.setMessage("Fetch data ");
        response.setStatus(200);
        response.setData(empD);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/all")
    public ResponseEntity<APIResponse<EmployeeResponseDto>> getAllEmployee(
            @RequestParam(name = "pageNo", defaultValue = "0", required = false) int pageNo,
            @RequestParam(name = "pageSize", defaultValue = "10", required = false) int pageSize, // 🟢 सुधार: डिफ़ॉल्ट साइज 10 किया
            @RequestParam(name = "sortBy", defaultValue = "id", required = false) String sortBy,
            @RequestParam(name = "sortDir", defaultValue = "asc", required = false) String sortDir  // 🟢 सुधार: डिफ़ॉल्ट डायरेक्शन 'asc' किया
    ) {
        EmployeeResponseDto employeeResponseDto = employeeService.getAllEmployee(pageNo, pageSize, sortBy, sortDir);
        APIResponse<EmployeeResponseDto> response = new APIResponse<>();
        response.setMessage("Fetch data successfully");
        response.setStatus(200);
        response.setData(employeeResponseDto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<APIResponse> deleteEmployee(long id) {
        EmployeeDto deleteEmp = employeeService.deleteEmployee(id);
        APIResponse<EmployeeDto> response = new APIResponse<>();
        response.setMessage("delete");
        response.setStatus(233);
        response.setData(deleteEmp);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
