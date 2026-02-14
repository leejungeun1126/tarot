package com.jungeun.tarotbackend.dto.request.reading;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ReadingCommentRequestDTO {

  @NotEmpty
  @Size(max = 200)
  private String comment;
}
