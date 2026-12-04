package com.armoraddon.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import net.minecraft.core.Holder;

/**
 * 能在细雪上行走的盔甲。
 *
 * <p>原版只有皮革靴子有这个能力，实现方式是覆写
 * {@code IItemExtension#canWalkOnPowderedSnow}——默认实现是
 * {@code stack.is(Items.LEATHER_BOOTS)}，返回 true 就能站在细雪上不陷下去。</p>
 *
 * <p>{@code PowderSnowBlock} 判断能否站立时会检查脚上那一格的物品：</p>
 *
 * <pre>
 * entity.getItemBySlot(EquipmentSlot.FEET).canWalkOnPowderedSnow(entity)
 * </pre>
 *
 * <p>所以只要靴子类覆写这个方法即可，不需要额外的事件或 Mixin。</p>
 */
public class SnowWalkArmorItem extends ArmorItem {
	public SnowWalkArmorItem(Holder<ArmorMaterial> material, ArmorItem.Type type,
							 Item.Properties properties) {
		super(material, type, properties);
	}

	/**
	 * 只有靴子能在细雪上走 —— 头盔、胸甲、护腿都不该有这能力，
	 * 所以这里按槽位判断，避免整套都变成"雪地靴"。
	 */
	@Override
	public boolean canWalkOnPowderedSnow(ItemStack stack, LivingEntity wearer) {
		return getType() == ArmorItem.Type.BOOTS;
	}
}
