package edu.iit.Model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class EventDocumentRequest {
    private String eventDocumentId;
    private String fileName;
    private String type;
    private String[] embeddings;

}
