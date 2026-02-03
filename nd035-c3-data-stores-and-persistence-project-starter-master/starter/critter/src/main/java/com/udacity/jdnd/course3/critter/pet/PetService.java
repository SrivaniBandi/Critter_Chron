package com.udacity.jdnd.course3.critter.pet;

import com.udacity.jdnd.course3.critter.user.Customer;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PetService {

    private final PetRepository petRepository;
    private final CustomerRepository customerRepository;

    public PetService(PetRepository petRepository,
                      CustomerRepository customerRepository) {
        this.petRepository = petRepository;
        this.customerRepository = customerRepository;
    }

    public Pet save(Pet pet, Long ownerId) {
        if (ownerId != null) {
            Customer owner = customerRepository.findById(ownerId)
                    .orElseThrow(RuntimeException::new);


            pet.setOwner(owner);
            owner.getPets().add(pet);
        }
        return petRepository.save(pet);
    }

    public Pet get(Long id) {
        return petRepository.findById(id)
                .orElseThrow(RuntimeException::new);
    }

    public List<Pet> getAll() {
        return petRepository.findAll();
    }

    public List<Pet> getByOwner(Long ownerId) {
        return petRepository.findByOwnerId(ownerId);
    }
}
