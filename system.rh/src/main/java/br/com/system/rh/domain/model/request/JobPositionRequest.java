package br.com.system.rh.domain.model.request;

import br.com.system.rh.domain.model.DepartmentEntity;
import br.com.system.rh.domain.model.status.JobStatusEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JobPositionRequest {

    private String title;
    private String description;
    private JobStatusEntity status;
    private DepartmentEntity departmentEntity;
}
