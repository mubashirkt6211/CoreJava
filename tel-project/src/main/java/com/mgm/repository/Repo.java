package com.mgm.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mgm.entity.State;
import com.mgm.entity.District;

@Repository
public class Repo {

    @Autowired
    private SessionFactory sessionFactory;

    public List<State> printstate() {
        Session session = sessionFactory.getCurrentSession();
        List<State> list = session.createQuery("FROM State", State.class).getResultList();
        System.out.println("States from DB: " + list);
        return list;
    }

    public List<District> printdistrict() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("FROM District", District.class).getResultList();
    }
}
