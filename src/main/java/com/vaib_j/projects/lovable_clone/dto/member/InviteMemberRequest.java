package com.vaib_j.projects.lovable_clone.dto.member;

import com.vaib_j.projects.lovable_clone.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
