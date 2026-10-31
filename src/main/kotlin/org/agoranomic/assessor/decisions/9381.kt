package org.agoranomic.assessor.decisions

import org.agoranomic.assessor.dsl.assessment
import org.agoranomic.assessor.dsl.receivers.ai
import org.agoranomic.assessor.dsl.receivers.quorum

@UseAssessment
fun assessment9381() = assessment {
    name("9381")
    quorum(5)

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
}