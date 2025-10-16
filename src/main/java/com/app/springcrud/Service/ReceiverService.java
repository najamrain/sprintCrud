package com.app.springcrud.Service;
import com.app.springcrud.Entities.Receiver;

import java.util.List;

//@Service
public interface ReceiverService {
    String createReciever(Receiver recieverby);
    List<Receiver> getAllRecievers();
}
