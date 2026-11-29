package org.agoranomic.assessor.decisions

import org.agoranomic.assessor.dsl.assessment
import org.agoranomic.assessor.dsl.receivers.ai
import org.agoranomic.assessor.dsl.receivers.quorum
import org.agoranomic.assessor.dsl.receivers.url
import org.agoranomic.assessor.dsl.votes.complexityBonuses
import org.agoranomic.assessor.dsl.votes.endorseOfficer
import org.agoranomic.assessor.dsl.votes.onOrdinaryProposals
import org.agoranomic.assessor.lib.vote.VoteKind.FOR
import org.agoranomic.assessor.lib.vote.VoteKind.PRESENT

@UseAssessment
fun assessment9381() = assessment {
    name("9381")
    url("https://mailman.agoranomic.org/cgi-bin/mailman/private/agora-official/2026-October/019675.html")
    quorum(5)

    strengths {
        default(3)
        min(0)
        max(15)

        onOrdinaryProposals {
            complexityBonuses {
                maxBonus(3)

                "Absurdor"(1) heldBy juan
                "ADoP"(2) heldBy Murphy
                "Arbitor"(2) heldBy Kate
                "Archivist"(1) heldBy kiako
                "Assessor"(3) heldBy Janet
                "Collar"(1) heldBy Mischief
                "Collector"(2) heldBy Mischief
                "Distributor"(0) heldBy omd
                "Executor"(1) heldBy Mischief
                "Herald"(2) heldBy snail
                "Illuminator"(1) heldBy Cosmo
                "Land Managor"(1) heldBy Murphy
                "Notary"(2) heldBy pizza723
                "Numerator"(1) heldBy Trigon
                "Prime Minister"(0) heldBy Kate
                "Promotor"(3) heldBy Cosmo
                "Referee"(2) heldBy ais523
                "Registrar"(1) heldBy juan
                "Rulekeepor"(3) heldBy Janet
                "Speaker"(0) heldBy Galle
                "Spendor"(1) heldBy Murphy
                "Tailor"(1) heldBy Murphy
                "Webmastor"(1) heldBy kiako
            }
        }
    }

    proposals(v4) {
        proposal(9381) {
            title("Less Pure")
            ai("1.5")
            author(Mischief)
            ordinary()

            text(
                """
Amend rule 2711 (Outshining the Sun) by replacing the text reading:

       Upon a correct announcement from a player that eir radiance is 100
       or more (correctly specifying the amount), e Outshines the Sun.

       When a pure player Outshines the Sun, the following happen in
       order:

       * That player (the Luminary) wins the game.

with:

       Upon a correct announcement from a player that eir radiance is 100
       or more (correctly specifying the amount), e Outshines the Sun and
       wins the game.

       When a player wins the game this way (syn. for such a player: the
       Luminary), the following happen in order:"""
            )
        }
    }

    voting {
        votes(Galle) {
            endorseOfficer("Referee", ais523) on 9381
        }

        votes(Ronic) {
            FOR on 9381
        }

        votes(Mischief) {
            FOR on 9381
        }

        votes(Janet) {
            PRESENT on 9381
        }

        votes(Murphy) {
            PRESENT on 9381
        }
    }
}