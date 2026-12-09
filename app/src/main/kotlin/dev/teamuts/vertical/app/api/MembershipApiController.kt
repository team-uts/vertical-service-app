package dev.teamuts.vertical.app.api

import dev.teamuts.shared.http.response.ApiCommonResponse
import dev.teamuts.vertical.domain.membership.dto.MembershipInfo
import dev.teamuts.vertical.domain.membership.usecase.GetMembershipEligibilityUseCase
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import java.time.ZonedDateTime
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Membership API", description = "Membership Domain")
@RestController
@RequestMapping("/v1/memberships")
class MembershipApiController(
  private val getMembershipEligibilityUseCase: GetMembershipEligibilityUseCase,
) {
  @Operation(
    summary = "Get Membership Eligibility",
    description =
      "Get membership eligibility information for a member at a specific transaction time",
  )
  @GetMapping("/eligibility")
  fun getMembershipEligibility(
    @RequestParam memberId: Long,
    @RequestParam transactedAt: ZonedDateTime,
  ): ApiCommonResponse<MembershipInfo.MembershipEligibility> {
    val result = getMembershipEligibilityUseCase.execute(memberId, transactedAt)

    return ApiCommonResponse.success(result)
  }
}
