package edu.iit.Model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventDocumentResponse {
    private String eventDocumentId;
    private String fileName;
    private String type;
    private String[] embeddings;
}
