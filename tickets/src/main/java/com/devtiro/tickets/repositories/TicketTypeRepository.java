package com.devtiro.tickets.repositories;

import com.devtiro.tickets.domain.entities.Ticket;
import com.devtiro.tickets.domain.entities.TicketType;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TicketTypeRepository extends JpaRepository<TicketType, UUID> {
    /*
    Elle dit à JPA/Hibernate d’appliquer un verrou d’écriture pessimiste sur la ligne récupérée.
    Imagine deux utilisateurs achètent en même temps un billet du même type :
    TicketType a un champ remainingSeats = 10
    Deux transactions lisent la valeur 10
    Les deux soustraient 1 → 9
    Les deux enregistrent 9 → on perd une place.
    Avec @Lock(PESSIMISTIC_WRITE), la deuxième transaction doit attendre que la première ait fini avant de lire et modifier la ligne.
     */

    @Query("SELECT tt FROM TicketType tt WHERE tt.id = :id")
    @Lock(LockModeType.PESSIMISTIC_WRITE) //Tant que la transaction n’est pas terminée (commit/rollback), aucune autre transaction ne peut la modifier ou obtenir un autre verrou d’écriture dessus.
    Optional<TicketType> findByIdWithLock(UUID id);
}
