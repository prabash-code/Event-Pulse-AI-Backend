package edu.iit.Model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class EventDocument {
    @Id
    private String eventDocumentId;
    private String fileName;
    private String type;
    private String[] embeddings;

}
