package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery")
public class DeliveryController
{
    @Autowired
    DeliveryService service;

    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery d)
    {
        return service.addDelivery(d);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable int id)
    {
        return service.deleteDelivery(id);
    }
}