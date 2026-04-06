package hu.pte.mik.prog4.gyakzh1.repository;

import hu.pte.mik.prog4.gyakzh1.model.Phone;
import hu.pte.mik.prog4.gyakzh1.util.IdProvider;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PhoneRepository {
    private static PhoneRepository INSTANCE; //lazy init
    private final IdProvider idProvider = IdProvider.getInstance();

    private final Map<Long, Phone> storage;

    private PhoneRepository(){
        this.storage = Stream.of(new Phone(idProvider.getNewId(), "IPhone", "13 pro", "12-3UTFBK-NBA62F-F"),
                        new Phone(idProvider.getNewId(), "OnePlus", "12", "G3-KHR6M-37D4K1-H"),
                        new Phone(this.idProvider.getNewId(), "Nokia", "3310", "FA-BNGF74-KG83JA-T"),
                        new Phone(this.idProvider.getNewId(), "Samsung", "Galaxy A15", "AA-HBA89J-84LD7D-D"),
                        new Phone(this.idProvider.getNewId(), "Alcatel", "5031G", "DA-BCJ62A-NSAJH5-S"))
                .collect(Collectors.toMap(Phone::getId, Function.identity()));
    }

    public static synchronized PhoneRepository getInstance(){ //lazy init
        if (INSTANCE == null){
            INSTANCE = new PhoneRepository();
        }
        return INSTANCE;
    }

    public Phone findById(Long id){
        return this.storage.get(id);
    }

    public List<Phone> findAll(){
        return List.copyOf(this.storage.values());
    }

    public Phone deleteById(Long id){
        return this.storage.remove(id);
    }

    public Phone create(String manufacturer, String type, String imei){
        Long newId = idProvider.getNewId();
        return this.storage.put(newId, new Phone(newId, manufacturer, type, imei));
    }

    public Phone update(Phone phone){
        if (this.storage.get(phone.getId()) != null){
            return this.storage.put(phone.getId(), phone);
        }
        else{
            throw new RuntimeException("Phone not found with ID: " + phone.getId());
        }
    }
}
