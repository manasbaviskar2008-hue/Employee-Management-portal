package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Announcement;
import com.example.demo.repository.AnnouncementRepository;

@Service
public class AnnouncementService {

    private final AnnouncementRepository repository;

    public AnnouncementService(AnnouncementRepository repository) {
        this.repository = repository;
    }

    public Announcement saveAnnouncement(Announcement announcement) {
        return repository.save(announcement);
    }

    public List<Announcement> getAllAnnouncements() {
        return repository.findAll();
    }

    public Optional<Announcement> getAnnouncementById(Long id) {
        return repository.findById(id);
    }

    public void deleteAnnouncement(Long id) {
        repository.deleteById(id);
    }
}