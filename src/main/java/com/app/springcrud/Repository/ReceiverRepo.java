package com.app.springcrud.Repository;
import com.app.springcrud.Entities.Receiver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceiverRepo extends JpaRepository<Receiver, Long> {
}
