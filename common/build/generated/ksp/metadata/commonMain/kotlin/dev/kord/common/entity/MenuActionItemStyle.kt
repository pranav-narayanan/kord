// THIS FILE IS AUTO-GENERATED, DO NOT EDIT!
@file:Suppress(names = ["IncorrectFormatting", "ReplaceArrayOfWithLiteral", "SpellCheckingInspection", "GrazieInspection"])

package dev.kord.common.entity

import kotlin.LazyThreadSafetyMode.PUBLICATION
import kotlinx.serialization.KSerializer
import kotlinx.serialization.Serializable
import kotlinx.serialization.descriptors.PrimitiveKind
import kotlinx.serialization.descriptors.PrimitiveSerialDescriptor
import kotlinx.serialization.descriptors.SerialDescriptor
import kotlinx.serialization.encoding.Decoder
import kotlinx.serialization.encoding.Encoder

/**
 * Style of a [menu action item][dev.kord.common.entity.ComponentType.MenuActionItem].
 *
 * See [MenuActionItemStyle]s in the [Discord Developer Documentation](https://docs.discord.com/developers/components/reference#menu-action-item-menu-action-item-styles).
 */
@Serializable(with = MenuActionItemStyle.Serializer::class)
public sealed class MenuActionItemStyle(
    /**
     * The raw value used by Discord.
     */
    public val `value`: Int,
) {
    final override fun equals(other: Any?): Boolean = this === other || (other is MenuActionItemStyle && this.value == other.value)

    final override fun hashCode(): Int = value.hashCode()

    final override fun toString(): String = if (this is Unknown) "MenuActionItemStyle.Unknown(value=$value)" else "MenuActionItemStyle.${this::class.simpleName}"

    /**
     * An unknown [MenuActionItemStyle].
     *
     * This is used as a fallback for [MenuActionItemStyle]s that haven't been added to Kord yet.
     */
    public class Unknown internal constructor(
        `value`: Int,
    ) : MenuActionItemStyle(value)

    /**
     * Plain white text.
     */
    public object Default : MenuActionItemStyle(1)

    /**
     * Red text.
     */
    public object Danger : MenuActionItemStyle(2)

    /**
     * Navigates to a URL.
     */
    public object Link : MenuActionItemStyle(3)

    internal object Serializer : KSerializer<MenuActionItemStyle> {
        override val descriptor: SerialDescriptor =
                PrimitiveSerialDescriptor("dev.kord.common.entity.MenuActionItemStyle", PrimitiveKind.INT)

        override fun serialize(encoder: Encoder, `value`: MenuActionItemStyle) {
            encoder.encodeInt(value.value)
        }

        override fun deserialize(decoder: Decoder): MenuActionItemStyle = from(decoder.decodeInt())
    }

    public companion object {
        /**
         * A [List] of all known [MenuActionItemStyle]s.
         */
        public val entries: List<MenuActionItemStyle> by lazy(mode = PUBLICATION) {
            listOf(
                Default,
                Danger,
                Link,
            )
        }

        /**
         * Returns an instance of [MenuActionItemStyle] with [MenuActionItemStyle.value] equal to the specified [value].
         */
        public fun from(`value`: Int): MenuActionItemStyle = when (value) {
            1 -> Default
            2 -> Danger
            3 -> Link
            else -> Unknown(value)
        }
    }
}
