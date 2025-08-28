package com.mgm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mgm.entity.District;
import com.mgm.entity.State;
import com.mgm.repository.Repo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class service {
    @Autowired
    private Repo repo;

    public List<State> printstate() {
        return repo.printstate();
    }

    public List<District> printdistrict() {
        return repo.printdistrict();
    }
}
