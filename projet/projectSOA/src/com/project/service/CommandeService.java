package com.project.service;

import java.util.List;

import com.project.entities.Commande;

public interface CommandeService {
	public boolean addCommande(Commande cmd, long id_client);
	public List<Commande> getCommandes(long ClientID);
	List<Commande> getCommande(Long idclient);
}
