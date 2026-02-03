package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import com.udacity.jdnd.course3.critter.user.Employee;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final EmployeeRepository employeeRepository;
    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public ScheduleService(ScheduleRepository scheduleRepository,
                           EmployeeRepository employeeRepository,
                           PetRepository petRepository,
                           CustomerRepository customerRepository) {
        this.scheduleRepository = scheduleRepository;
        this.employeeRepository = employeeRepository;
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    /* ================= CREATE ================= */

    public Schedule createSchedule(ScheduleDTO dto) {

        Schedule schedule = new Schedule();
        schedule.setDate(dto.getDate());
        schedule.setActivities(dto.getActivities());

        List<Employee> employees = new ArrayList<>();
        if (dto.getEmployeeIds() != null) {
            for (Long empId : dto.getEmployeeIds()) {
                employeeRepository.findById(empId)
                        .ifPresent(employees::add);
            }
        }

        List<Pet> pets = new ArrayList<>();
        if (dto.getPetIds() != null) {
            for (Long petId : dto.getPetIds()) {
                petRepository.findById(petId)
                        .ifPresent(pets::add);
            }
        }

        schedule.setEmployees(employees);
        schedule.setPets(pets);

        return scheduleRepository.save(schedule);
    }

    /* ================= READ ================= */

    @Transactional(readOnly = true)
    public List<Schedule> getAll() {
        return scheduleRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Schedule> getByEmployee(long employeeId) {
        return scheduleRepository.findByEmployeesId(employeeId);
    }

    @Transactional(readOnly = true)
    public List<Schedule> getByPet(long petId) {
        return scheduleRepository.findByPetsId(petId);
    }

    @Transactional(readOnly = true)
    public List<Schedule> getByCustomer(long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(RuntimeException::new);

        List<Schedule> result = new ArrayList<>();

        for (Pet pet : customer.getPets()) {
            List<Schedule> petSchedules =
                    scheduleRepository.findByPetsId(pet.getId());

            for (Schedule s : petSchedules) {
                if (!result.contains(s)) {
                    result.add(s);
                }
            }
        }

        return result;
    }
}
