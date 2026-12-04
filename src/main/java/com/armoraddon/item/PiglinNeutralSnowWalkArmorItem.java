package com.armoraddon.item;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * 既让猪灵保持中立、又能在细雪上行走的盔甲。
 *
 * <p>金锁链加衬与合金锁链加衬的靴子用这个类。继承关系是
 * {@link PiglinNeutralArmorItem} 而不是 {@link SnowWalkArmorItem} ——
 * 两者都直接继承 {@code ArmorItem}，Java 没有多继承，所以只能各写一份
 * {@code canWalkOnPowderedSnow}。</p>
 */
public class PiglinNeutralSnowWalkArmorItem extends PiglinNeutralArmorItem {
	public PiglinNeutralSnowWalkArmorItem(Holder<ArmorMaterial> material, ArmorItem.Type type,
										  Item.Properties properties) {
		super(material, type, properties);
	}

	/** 只有靴子能在细雪上走，其余部位保持原样。 */
	@Override
	public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
		return getType() == ArmorItem.Type.BOOTS;
	}
}
