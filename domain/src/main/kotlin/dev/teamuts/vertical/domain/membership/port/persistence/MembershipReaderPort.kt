package dev.teamuts.vertical.domain.membership.port.persistence

import dev.teamuts.vertical.domain.membership.model.Membership

interface MembershipReaderPort {
  fun retrieveOrNullByMemberIdWithPlan(memberId: Long): Membership?
}
