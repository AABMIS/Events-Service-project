/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.EventsService.model;

import jakarta.persistence.*;
import lombok.*;

@Entity//   بأن هذا الكلاس هو كيان يجب ربطه بجدول في قاعدة البيانات Spring  تخبر 
@Table(name = "events")//  تحدد اسم الجدول الذي سيتم إنشاؤه في قاعدة البيانات.
@Data//   لتقليل كتابة الكود المتكرر(getters, setters, toString, constructors) ً اوهي تقوم بانشاء  تلقائيا كل الكود المكرر مثلLombok هذه من مكتبة
@NoArgsConstructor//ينشئ تلقائيًا constructor فارغ بدون معاملات
@AllArgsConstructor//ينشئ constructor بكل الحقول.
@Builder//يضيف طريقة بناء (Builder pattern) لتسهيل إنشاء الكائنات.
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clubId;

    private String title;

    private String category; // Workshop, Competition, etc.

    @Enumerated(EnumType.STRING)
    private Status status;

    private Boolean isPaid;

    public enum Status {
        DRAFT, PUBLISHED, CANCELLED
        /*
        DRAFT: الحدث قيد الإعداد، لم يُنشر بعد.
        PUBLISHED: الحدث منشور ومتاح للجميع.
        CANCELLED: الحدث أُلغي.
        */
    }
}