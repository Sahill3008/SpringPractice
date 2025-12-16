package com.restapiwithrespStruMobile.service;

import com.restapiwithrespStruMobile.entity.Mobile;
import com.restapiwithrespStruMobile.repository.MobileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MobileService {

    @Autowired
    private MobileRepository mobileRepository;

    public Mobile addMobile(Mobile mobile) {
        return mobileRepository.save(mobile);
    }

    public List<Mobile> getAllMobiles() {
        return mobileRepository.findAll();
    }

    public Optional<Mobile> getMobileById(Long id) {
        return mobileRepository.findById(id);
    }

    public Mobile updateMobile(Long id, Mobile mobile) {
        Optional<Mobile> existingMobile = mobileRepository.findById(id);
        if (existingMobile.isPresent()) {
            Mobile m = existingMobile.get();
            if (mobile.getBrand() != null) {
                m.setBrand(mobile.getBrand());
            }
            if (mobile.getPrice() != null) {
                m.setPrice(mobile.getPrice());
            }
            return mobileRepository.save(m);
        }
        return null;
    }

    public boolean deleteMobile(Long id) {
        if (mobileRepository.existsById(id)) {
            mobileRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
