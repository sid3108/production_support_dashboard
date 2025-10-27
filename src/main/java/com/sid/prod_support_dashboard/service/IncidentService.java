package com.sid.prod_support_dashboard.service;

import com.sid.prod_support_dashboard.entity.Incident;
import com.sid.prod_support_dashboard.repository.IncidentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public Incident createIncident(Incident incident) {
        return incidentRepository.save(incident);
    }

    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    public Optional<Incident> getIncidentById(UUID id) {
        return incidentRepository.findById(id);
    }

    public Incident updateIncident(UUID id, Incident updatedIncident) {
        return incidentRepository.findById(id)
                .map(existingIncident -> {
                    existingIncident.setTitle(updatedIncident.getTitle());
                    existingIncident.setDescription(updatedIncident.getDescription());
                    existingIncident.setPriority(updatedIncident.getPriority());
                    existingIncident.setStatus(updatedIncident.getStatus());
                    existingIncident.setAssignedTo(updatedIncident.getAssignedTo());
                    // Don't update createdAt; updatedAt is handled automatically
                    return incidentRepository.save(existingIncident);
                })
                .orElseThrow(() -> new RuntimeException("Incident not found with id " + id));
    }

    public void deleteIncident(UUID id) {
        incidentRepository.deleteById(id);
    }
}
