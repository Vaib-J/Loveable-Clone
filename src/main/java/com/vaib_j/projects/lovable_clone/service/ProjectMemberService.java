package com.vaib_j.projects.lovable_clone.service;

import com.vaib_j.projects.lovable_clone.dto.member.InviteMemberRequest;
import com.vaib_j.projects.lovable_clone.dto.member.MemberResponse;
import com.vaib_j.projects.lovable_clone.dto.member.UpdateMemberRoleRequest;

import java.util.List;

public interface ProjectMemberService {
    List<MemberResponse> getProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);

    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId);

    void removeProjectMember(Long projectId, Long memberId, Long userId);
}
