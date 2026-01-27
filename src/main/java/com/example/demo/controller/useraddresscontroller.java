package com.example.demo.controller;

import com.example.demo.models.useraddress;
import com.example.demo.models.users;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-address")
public class useraddresscontroller {

    private final useraddressrepository addressRepository;

    public useraddresscontroller(useraddressrepository addressRepository) {
        this.addressRepository = addressRepository;
    }

    // Create a new address
    @PostMapping("/create")
    public ResponseEntity<useraddress> createAddress(@RequestBody useraddress address) {
        return ResponseEntity.ok(addressRepository.save(address));
    }

    // Update an address by ID
    @PutMapping("/{id}")
    public ResponseEntity<useraddress> updateAddress(@PathVariable Integer id, @RequestBody useraddress address) {
        return addressRepository.findById(id)
                .map(existing -> {
                    existing.setAddressLine1(address.getAddressLine1());
                    existing.setAddressLine2(address.getAddressLine2());
                    existing.setCity(address.getCity());
                    existing.setState(address.getState());
                    existing.setCountry(address.getCountry());
                    existing.setPincode(address.getPincode());
                    return ResponseEntity.ok(addressRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Get address by ID
    @GetMapping("/{id}")
    public ResponseEntity<useraddress> getAddressById(@PathVariable Integer id) {
        return addressRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get all addresses
    @GetMapping("/all")
    public ResponseEntity<List<useraddress>> getAllAddresses() {
        return ResponseEntity.ok(addressRepository.findAll());
    }

    // Get addresses by user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<useraddress>> getAddressesByUser(@PathVariable Integer userId) {
        users user = new users();
        user.setId(userId);
        return ResponseEntity.ok(addressRepository.findByUser(user));
    }

    // Delete address by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAddress(@PathVariable Integer id) {
        addressRepository.deleteById(id);
        return ResponseEntity.ok("Address deleted successfully");
    }
}
