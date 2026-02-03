package com.udacity.jdnd.course3.critter.schedule;

import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.user.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    /* ===== METHODS REQUIRED BY CritterFunctionalTest ===== */

    public ScheduleDTO createSchedule(ScheduleDTO dto) {
        Schedule saved = scheduleService.createSchedule(dto);
        return convertToDTO(saved);
    }

    public List<ScheduleDTO> getAllSchedules() {
        List<Schedule> schedules = scheduleService.getAll();
        return convertList(schedules);
    }

    public List<ScheduleDTO> getScheduleForEmployee(long employeeId) {
        List<Schedule> schedules = scheduleService.getByEmployee(employeeId);
        return convertList(schedules);
    }

    public List<ScheduleDTO> getScheduleForPet(long petId) {
        List<Schedule> schedules = scheduleService.getByPet(petId);
        return convertList(schedules);
    }

    public List<ScheduleDTO> getScheduleForCustomer(long customerId) {
        List<Schedule> schedules = scheduleService.getByCustomer(customerId);
        return convertList(schedules);
    }

    /* ===== REST ENDPOINTS ===== */

    @PostMapping
    public ScheduleDTO addSchedule(@RequestBody ScheduleDTO dto) {
        return createSchedule(dto);
    }

    @GetMapping
    public List<ScheduleDTO> listSchedules() {
        return getAllSchedules();
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> listByEmployee(@PathVariable long employeeId) {
        return getScheduleForEmployee(employeeId);
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> listByPet(@PathVariable long petId) {
        return getScheduleForPet(petId);
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> listByCustomer(@PathVariable long customerId) {
        return getScheduleForCustomer(customerId);
    }

    /* ===== DTO CONVERTERS (INTENTIONALLY IMPERATIVE) ===== */

    private List<ScheduleDTO> convertList(List<Schedule> schedules) {
        List<ScheduleDTO> result = new ArrayList<>();
        for (Schedule s : schedules) {
            result.add(convertToDTO(s));
        }
        return result;
    }

    private ScheduleDTO convertToDTO(Schedule schedule) {

        ScheduleDTO dto = new ScheduleDTO();
        dto.setId(schedule.getId());
        dto.setDate(schedule.getDate());
        dto.setActivities(schedule.getActivities());

        List<Long> employeeIds = new ArrayList<>();
        for (Employee e : schedule.getEmployees()) {
            employeeIds.add(e.getId());
        }
        dto.setEmployeeIds(employeeIds);

        List<Long> petIds = new ArrayList<>();
        for (Pet p : schedule.getPets()) {
            petIds.add(p.getId());
        }
        dto.setPetIds(petIds);

        return dto;
    }
}
