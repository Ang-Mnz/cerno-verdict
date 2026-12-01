
package fr.cernoverdict.senatus.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import fr.cernoverdict.senatus.entity.MotionEvent;

public interface MotionEventRepository extends JpaRepository<MotionEvent, String> {
}
