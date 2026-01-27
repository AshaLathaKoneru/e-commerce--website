package com.example.demo.services;

import com.example.demo.models.useraddress;
import com.example.demo.models.users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class useraddressController {

    @Autowired
    private userrolesservice addressService;

    // Create or save a new address
    @PostMapping
    public ResponseEntity<useraddress> saveAddress(@RequestBody useraddress address) {
        useraddress savedAddress = addressService.saveAddress(address);
        return ResponseEntity.ok(savedAddress);
    }

    // Get address by ID
    @GetMapping("/{id}")
    public ResponseEntity<useraddress> getAddressById(@PathVariable Integer id) {
        useraddress address = addressService.getRoleById(id);
        if (address != null) {
            return ResponseEntity.ok(address);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Get all addresses for a user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<useraddress>> getAddressesByUser(@PathVariable Integer userId) {
        users user = new users();
        user.setId(userId);  // Assuming you just need the ID to fetch addresses
        List<useraddress> addresses = addressService.getAddressesByUser(user);
        return ResponseEntity.ok(addresses);
    }

    // Update an existing address
    @PutMapping("/{id}")
    public ResponseEntity<useraddress> updateAddress(@PathVariable Integer id, @RequestBody useraddress address) {
        useraddress existing = addressService.getRoleById(id);
        if (existing != null) {
            existing.setAddressLine1(address.getAddressLine1());
            existing.setAddressLine2(address.getAddressLine2());
            existing.setCity(address.getCity());
            existing.setState(address.getState());
            existing.setCountry(address.getCountry());
            existing.setPincode(address.getPincode());
            useraddress updated = addressService.saveAddress(existing);
            return ResponseEntity.ok(updated);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete an address by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Integer id) {
        addressService.deleteAddress(id);
        return ResponseEntity.noContent().build();
    }
}
