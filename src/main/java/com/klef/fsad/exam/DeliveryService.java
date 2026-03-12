package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService
{
    @Autowired
    DeliveryRepository repo;

    public Delivery addDelivery(Delivery d)
    {
        return repo.save(d);
    }

    public String deleteDelivery(int id)
    {
        repo.deleteById(id);
        return "Deleted Successfully";
    }
}