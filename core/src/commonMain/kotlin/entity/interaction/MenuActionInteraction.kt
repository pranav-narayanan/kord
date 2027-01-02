package dev.kord.core.entity.interaction

import dev.kord.core.Kord
import dev.kord.core.cache.data.InteractionData
import dev.kord.core.entity.Guild
import dev.kord.core.entity.component.MenuActionItemComponent
import dev.kord.core.supplier.EntitySupplier
import dev.kord.core.supplier.EntitySupplyStrategy

/** A [ComponentInteraction] created when a user presses a [menu action item][MenuActionItemComponent]. */
public sealed interface MenuActionInteraction : ComponentInteraction {

    override val component: MenuActionItemComponent
        get() = message.overflowMenus
            .map { it.interactionActionItems }
            .first { componentId in it }[componentId]!!

    override fun withStrategy(strategy: EntitySupplyStrategy<*>): MenuActionInteraction
}

/** A [MenuActionInteraction] that took place in a global context (e.g. a DM). */
public class GlobalMenuActionInteraction(
    override val data: InteractionData,
    override val kord: Kord,
    override val supplier: EntitySupplier
) : MenuActionInteraction, GlobalComponentInteraction {

    override fun withStrategy(strategy: EntitySupplyStrategy<*>): GlobalMenuActionInteraction =
        GlobalMenuActionInteraction(data, kord, strategy.supply(kord))

    override fun equals(other: Any?): Boolean = other is GlobalMenuActionInteraction && this.id == other.id
    override fun hashCode(): Int = id.hashCode()
    override fun toString(): String =
        "GlobalMenuActionInteraction(data=$data, kord=$kord, supplier=$supplier)"
}

/** A [MenuActionInteraction] that took place in the context of a [Guild]. */
public class GuildMenuActionInteraction(
    override val data: InteractionData,
    override val kord: Kord,
    override val supplier: EntitySupplier
) : MenuActionInteraction, GuildComponentInteraction {

    override fun withStrategy(strategy: EntitySupplyStrategy<*>): GuildMenuActionInteraction =
        GuildMenuActionInteraction(data, kord, strategy.supply(kord))

    override fun equals(other: Any?): Boolean = other is GuildMenuActionInteraction && this.id == other.id
    override fun hashCode(): Int = id.hashCode()
    override fun toString(): String =
        "GuildMenuActionInteraction(data=$data, kord=$kord, supplier=$supplier)"
}
