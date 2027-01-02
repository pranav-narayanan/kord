package dev.kord.core.cache.data

import dev.kord.common.entity.DiscordOverflowMenuGroup
import dev.kord.common.entity.optional.Optional
import kotlinx.serialization.Serializable

@Serializable
public data class OverflowMenuGroupData(
    val label: Optional<String> = Optional.Missing(),
    val components: List<ChatComponentData>
) {
    public companion object {
        public fun from(entity: DiscordOverflowMenuGroup): OverflowMenuGroupData = with(entity) {
            OverflowMenuGroupData(
                label = label,
                components = components.map { ComponentData.from(it) as ChatComponentData }
            )
        }
    }
}