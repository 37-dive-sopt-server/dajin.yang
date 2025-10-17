package org.sopt.controller.dto;

import org.sopt.domain.Gender;

import java.time.LocalDate;

public record MemberCreateReq(
        String name,
        String email,
        LocalDate birthDate,
        Gender gender
) {
}
