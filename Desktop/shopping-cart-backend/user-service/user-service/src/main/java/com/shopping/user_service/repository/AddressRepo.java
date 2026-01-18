package com.shopping.user_service.repository;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shopping.user_service.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Long> {
    Optional<Address> findByUsesrId(Long userId);

}
