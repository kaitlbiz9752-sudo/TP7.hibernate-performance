package com.example;

import com.example.model.User;
import com.example.model.Order;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-performance");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Création d'un utilisateur
            User user = new User("Alice");
            em.persist(user);

            // Création de plusieurs commandes
            for (int j = 1; j <= 10; j++) {
                Order order = new Order();
                order.setProductName("Product " + j);
                order.setQuantity(j * 10);
                // Ajout de la commande via la méthode utilitaire
                user.addOrder(order);
                em.persist(order);
            }

            em.getTransaction().commit();

            // Affichage des commandes de l'utilisateur
            System.out.println("User: " + user.getName());
            user.getOrders().forEach(o ->
                    System.out.println("Order: " + o.getProductName() + ", Quantity: " + o.getQuantity()));
        } finally {
            em.close();
            emf.close();
        }
    }
}
