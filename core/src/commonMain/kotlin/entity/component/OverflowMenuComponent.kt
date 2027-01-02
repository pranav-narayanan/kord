package dev.kord.core.entity.component

import dev.kord.common.entity.ComponentType
import dev.kord.common.entity.MenuActionItemStyle
import dev.kord.common.entity.optional.orEmpty
import dev.kord.common.entity.optional.value
import dev.kord.core.cache.data.ChatComponentData
import dev.kord.core.cache.data.OverflowMenuGroupData
import dev.kord.core.entity.ReactionEmoji

public class OverflowMenuComponent(override val data: ChatComponentData) : Component {
    override val type: ComponentType
        get() = ComponentType.OverflowMenu

    public val groups: List<OverflowMenuGroup>
        get() = data.groups.orEmpty().map { OverflowMenuGroup(it) }

    /**
     * All [MenuActionItemComponent]s of this overflow menu.
     *
     * @see [OverflowMenuGroup.actionItems]
     */
    public val actionItems: List<MenuActionItemComponent>
        get() = groups.flatMap { it.actionItems }

    /**
     * The [MenuActionItemComponent]s of this overflow menu that are not link items, indexed by their
     * [customId][MenuActionItemComponent.customId] (which is always present on these items).
     *
     * @see [OverflowMenuGroup.actionItems]
     */
    public val interactionActionItems: Map<String, MenuActionItemComponent>
        get() = groups.map { it.interactionActionItems }
            .flatMap { it.entries }
            .associate { it.toPair() }

    /**
     * The [MenuActionItemComponent]s of this overflow menu that are link items.
     * [MenuActionItemComponent.url] is always present in these items.
     *
     * @see [OverflowMenuGroup.actionItems]
     */
    public val linkActionItems: List<MenuActionItemComponent>
        get() = groups.flatMap { it.linkActionItems }
}

public class OverflowMenuGroup(public val data: OverflowMenuGroupData) {
    public val label: String?
        get() = data.label.value

    public val actionItems: List<MenuActionItemComponent>
        get() = data.components.map { MenuActionItemComponent(it) }

    /**
     * The [MenuActionItemComponent]s of this overflow menu group that are not link items, indexed by their
     * [customId][MenuActionItemComponent.customId] (which is always present on these items).
     *
     * @see actionItems
     */
    public val interactionActionItems: Map<String, MenuActionItemComponent>
        get() = actionItems.filterNot { it.customId == null }
            .associateBy { it.customId!! }

    /**
     * The [MenuActionItemComponent]s of this overflow menu group that are link items.
     * [MenuActionItemComponent.url] is always present in these items.
     *
     * @see actionItems
     */
    public val linkActionItems: List<MenuActionItemComponent>
        get() = actionItems.filter { it.url != null }
}

public class MenuActionItemComponent(override val data: ChatComponentData) : Component {
    override val type: ComponentType
        get() = ComponentType.MenuActionItem

    /** ID for the action item; 1-100 characters. */
    public val customId: String?
        get() = data.customId.value

    /** Label for the action item; 1-80 characters. */
    public val label: String
        get() = data.label.value!!

    /** Style of the action item; default is [dev.kord.common.entity.MenuActionItemStyle.Default] */
    public val style: MenuActionItemStyle?
        get() = data.style.value?.run { MenuActionItemStyle.from(this) }

    /** Description for the action item; 1-100 characters. */
    public val description: String?
        get() = data.description.value

    /** URL for the action item if it is a link; Max 512 characters. */
    public val url: String?
        get() = data.url.value

    /** The emoji that appears on the action item, if present */
    public val emoji: ReactionEmoji?
        get() = data.emoji.value?.run { ReactionEmoji.from(this) }

    /** Whether this action item can be clicked */
    public val disabled: Boolean get() = data.disabled.discordBoolean
}