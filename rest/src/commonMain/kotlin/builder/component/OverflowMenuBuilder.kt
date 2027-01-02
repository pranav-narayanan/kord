package dev.kord.rest.builder.component

import dev.kord.common.annotation.KordDsl
import dev.kord.common.entity.ComponentType
import dev.kord.common.entity.DiscordChatComponent
import dev.kord.common.entity.DiscordComponent
import dev.kord.common.entity.DiscordOverflowMenuGroup
import dev.kord.common.entity.DiscordPartialEmoji
import dev.kord.common.entity.MenuActionItemStyle
import dev.kord.common.entity.optional.Optional
import dev.kord.common.entity.optional.OptionalInt
import dev.kord.common.entity.optional.delegate.delegate
import kotlin.contracts.InvocationKind
import kotlin.contracts.contract

@KordDsl
public class OverflowMenuBuilder : AccessoryComponentBuilder, ActionRowComponentBuilder {
    public var groups: MutableList<OverflowMenuGroupBuilder> = mutableListOf()

    public inline fun group(builder: OverflowMenuGroupBuilder.() -> Unit) {
        contract {
            callsInPlace(builder, InvocationKind.EXACTLY_ONCE)
        }

        groups.add(
            OverflowMenuGroupBuilder().apply(builder)
        )
    }

    override fun build(): DiscordComponent = DiscordChatComponent(
        type = ComponentType.OverflowMenu,
        groups = Optional(groups.map { it.build() })
    )
}

@KordDsl
public class OverflowMenuGroupBuilder {
    private var _label: Optional<String> = Optional.Missing()

    public var label: String? by ::_label.delegate()

    public val components: MutableList<MenuActionItemBuilder> = mutableListOf()

    public inline fun interactionItem(
        style: MenuActionItemStyle,
        customId: String,
        label: String,
        builder: MenuActionItemBuilder.InteractionItemBuilder.() -> Unit,
    ) {
        contract {
            callsInPlace(builder, InvocationKind.EXACTLY_ONCE)
        }

        components.add(
            MenuActionItemBuilder.InteractionItemBuilder(style, customId, label).apply(builder)
        )
    }

    public inline fun linkItem(
        url: String,
        label: String,
        builder: MenuActionItemBuilder.LinkItemBuilder.() -> Unit,
    ) {
        contract {
            callsInPlace(builder, InvocationKind.EXACTLY_ONCE)
        }

        components.add(
            MenuActionItemBuilder.LinkItemBuilder(url, label).apply(builder)
        )
    }

    public fun build(): DiscordOverflowMenuGroup = DiscordOverflowMenuGroup(
        label = _label,
        components = components.map { it.build() }
    )
}

@KordDsl
public sealed class MenuActionItemBuilder : DisableableComponentBuilder() {
    @Suppress("PropertyName")
    protected var _emoji: Optional<DiscordPartialEmoji> = Optional.Missing()
        private set

    /**
     * The emoji that appears on the item.
     */
    public var emoji: DiscordPartialEmoji? by ::_emoji.delegate()

    @Suppress("PropertyName")
    protected var _description: Optional<String> = Optional.Missing()
        private set

    /**
     * The description of the item, 1-100 characters.
     */
    public var description: String? by ::_description.delegate()

    abstract override fun build(): DiscordChatComponent

    /**
     * A builder for a menu action item that can create Interactions when clicked.
     *
     * @param style the style of this item, [MenuActionItemStyle.Link] is not valid.
     * @param customId the ID of this item, used to identify component interactions.
     */
    @KordDsl
    public class InteractionItemBuilder(
        public var style: MenuActionItemStyle,
        public var customId: String,
        public var label: String
    ) : MenuActionItemBuilder() {
        override fun build(): DiscordChatComponent = DiscordChatComponent(
            type = ComponentType.MenuActionItem,
            style = OptionalInt.Value(style.value),
            label = Optional(label),
            emoji = _emoji,
            description = _description,
            customId = Optional(customId),
            disabled = _disabled,
        )
    }

    /**
     * A menu action item that links to the [url].
     *
     * @param url The url to open when clicked.
     */
    @KordDsl
    public class LinkItemBuilder(
        public var url: String,
        public var label: String
    ) : MenuActionItemBuilder() {
        override fun build(): DiscordChatComponent = DiscordChatComponent(
            type = ComponentType.MenuActionItem,
            style = OptionalInt.Value(MenuActionItemStyle.Link.value),
            label = Optional(label),
            emoji = _emoji,
            description = _description,
            url = Optional(url),
            disabled = _disabled,
        )
    }
}
