package com.udacity.jdnd.course3.critter.user;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserService {

    private final CustomerRepository customerRepo;
    private final EmployeeRepository employeeRepo;
    private final PetRepository petRepo;

    public UserService(CustomerRepository customerRepo,
                       EmployeeRepository employeeRepo,
                       PetRepository petRepo) {
        this.customerRepo = customerRepo;
        this.employeeRepo = employeeRepo;
        this.petRepo = petRepo;
    }

    /* ================= CUSTOMER ================= */

    public Customer saveCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer findOwnerByPet(long petId) {
        Pet pet = petRepo.findById(petId)
                .orElseThrow(RuntimeException::new);
        return pet.getOwner();
    }

    /* ================= EMPLOYEE ================= */

    public Employee saveEmployee(Employee employee) {
        return employeeRepo.save(employee);
    }

    public Employee getEmployee(long id) {
        return employeeRepo.findById(id)
                .orElseThrow(RuntimeException::new);
    }

    public void updateAvailability(long employeeId, Set<DayOfWeek> days) {
        Employee employee = getEmployee(employeeId);
        employee.setDaysAvailable(days);
        employeeRepo.save(employee);
    }

    public List<Employee> findAvailableEmployees(EmployeeRequestDTO request) {
        return employeeRepo.findAll()
                .stream()
                .filter(e -> e.getDaysAvailable() != null)
                .filter(e -> e.getDaysAvailable().contains(request.getDate().getDayOfWeek()))
                .filter(e -> e.getSkills().containsAll(request.getSkills()))
                .collect(Collectors.toList());
    }
}
