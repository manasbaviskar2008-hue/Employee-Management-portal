package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Announcement;
import com.example.demo.service.AnnouncementService;

@RestController
@RequestMapping("/api/announcements")
public class AnnouncementController {

    private final AnnouncementService announcementService;

    public AnnouncementController(AnnouncementService announcementService) {
        this.announcementService = announcementService;
    }

    @GetMapping
    public ResponseEntity<List<Announcement>> getAllAnnouncements() {
        return ResponseEntity.ok(
                announcementService.getAllAnnouncements()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Announcement> getAnnouncementById(
            @PathVariable Long id) {

        return announcementService.getAnnouncementById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Announcement> createAnnouncement(
            @RequestBody Announcement announcement) {

        return ResponseEntity.ok(
                announcementService.saveAnnouncement(announcement)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Announcement> updateAnnouncement(
            @PathVariable Long id,
            @RequestBody Announcement announcement) {

        return announcementService.getAnnouncementById(id)
                .map(existing -> {

                    existing.setTitle(announcement.getTitle());
                    existing.setMessage(announcement.getMessage());
                    existing.setCreatedAt(announcement.getCreatedAt());

                    return ResponseEntity.ok(
                            announcementService.saveAnnouncement(existing)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAnnouncement(
            @PathVariable Long id) {

        if (announcementService.getAnnouncementById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        announcementService.deleteAnnouncement(id);

        return ResponseEntity.noContent().build();
    }
}