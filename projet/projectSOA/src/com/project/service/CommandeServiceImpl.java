package com.project.service;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.project.entities.Client;
import com.project.entities.Commande;

public class CommandeServiceImpl implements CommandeService {

	
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("projet");
	EntityManager em = emf.createEntityManager();	
	@Override
	public boolean addCommande(Commande cmd, long id_client) {
		try {
	        if (!em.getTransaction().isActive())
	            em.getTransaction().begin();
	            
	        Client client = cls.getClientById(id_client);
	        cmd.setClient(client);
	        
	        em.persist(cmd);
	        em.getTransaction().commit();
	        em.clear();
	        
	        return true;
	    } catch (Exception e) {
	        e.printStackTrace();
	        if (em.getTransaction().isActive())
	            em.getTransaction().rollback();
	            
	        return false;
	    }
	}

	@Override
	public List<Commande> getCommande(Long idclient) {
	    try {
	        if (!em.getTransaction().isActive())
	            em.getTransaction().begin();
	            
	        return em.createQuery(
	            "SELECT c FROM Commande c WHERE c.client.id = :idClient", 
	            Commande.class
	        )
	        .setParameter("idClient", idclient)
	        .getResultList();
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }

}

	@Override
	public List<Commande> getCommandes(long ClientID) {
		// TODO Auto-generated method stub
		return null;
	}
