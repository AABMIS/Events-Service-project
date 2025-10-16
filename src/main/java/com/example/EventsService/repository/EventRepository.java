/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.example.EventsService.repository;

import com.example.EventsService.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
/*
JpaRepository: CRUD (save، findAll، delete...) يعطيك تلقائيا الدولال
findByClubId: clubId دالة إضافية لاسترجاع الأحداث حسب .
@Repository: ومسؤال عن وصول للبياناتRepostory بان هذه الواجهة هي مكونspringتخبر 
*/
@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByClubId(Long clubId);
}