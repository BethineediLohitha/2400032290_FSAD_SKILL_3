package com.lohitha.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.lohitha.loader.ProductDataLoader;
import com.lohitha.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        ProductDataLoader.loadSampleProducts(session);

        session.close();
        factory.close();
    }
}