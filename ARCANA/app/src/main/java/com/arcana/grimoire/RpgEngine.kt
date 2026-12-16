package com.arcana.grimoire

import android.content.SharedPreferences
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.json.JSONArray
import org.json.JSONObject

private data class RpgItem(
    val id: String, val nameRu: String, val nameEn: String, val rarity: String,
    val slot: String, val attack: Int = 0, val defense: Int = 0, val price: Int = 0
)
private data class RpgProfile(
    val strength: Int = 2, val intellect: Int = 2, val vitality: Int = 2, val agility: Int = 2,
    val spentPoints: Int = 0, val gold: Int = 80, val crystals: Int = 0,
    val location: String = "crossroads", val expedition: Boolean = false, val encounter: Int = 0,
    val storyStep: Int = 0, val inventory: List<String> = listOf("novice_staff", "traveller_cloak", "herb", "herb"),
    val equipped: Map<String, String> = mapOf("weapon" to "novice_staff", "armor" to "traveller_cloak"),
    val portrait: String = "mage",
    val disciplineXp: Map<String, Int> = mapOf("Arcana" to 0, "Alchemy" to 0, "Exploration" to 0, "Wisdom" to 0, "Crafting" to 0, "Companionship" to 0)
)

private val rpgItems = listOf(
    RpgItem("novice_staff", "Посох ученика", "Novice Staff", "Common", "weapon", 2, price = 0),
    RpgItem("traveller_cloak", "Плащ странника", "Traveller Cloak", "Common", "armor", defense = 2),
    RpgItem("oak_wand", "Дубовый жезл", "Oak Wand", "Uncommon", "weapon", 5, price = 45),
    RpgItem("moonweave", "Лунная мантия", "Moonweave Robe", "Rare", "armor", defense = 6, price = 90),
    RpgItem("star_charm", "Звёздный талисман", "Star Charm", "Epic", "charm", 2, 2, 160),
    RpgItem("iron_ring", "Кольцо хранителя", "Warden Ring", "Uncommon", "charm", 1, 2, 65),
    RpgItem("herb", "Лунная трава", "Moon Herb", "Common", "material", price = 8),
    RpgItem("ore", "Сумеречная руда", "Dusk Ore", "Common", "material", price = 12),
    RpgItem("healing_potion", "Зелье восстановления", "Healing Potion", "Uncommon", "consumable", price = 25),
    RpgItem("ember_blade", "Клинок искры", "Ember Blade", "Rare", "weapon", 8, 1, 130)
)
private data class RpgLocation(val id: String, val ru: String, val en: String, val detailRu: String, val detailEn: String, val meters: Long, val icon: String)
private val rpgLocations = listOf(
    RpgLocation("crossroads", "Перекрёсток путников", "Wayfarer's Crossroads", "Безопасное начало пути. Здесь сходятся старые дороги.", "A safe beginning where old roads meet.", 0, "⌂"),
    RpgLocation("whispering", "Шепчущий лес", "Whispering Woods", "Лес отвечает тем, кто умеет слушать.", "The forest answers those who know how to listen.", 5000, "♧"),
    RpgLocation("glasslake", "Стеклянное озеро", "Glasslake", "Под гладью мерцают забытые руны.", "Forgotten runes shimmer beneath the surface.", 15000, "◇"),
    RpgLocation("ashacademy", "Академия пепла", "Academy of Ashes", "Закрытые залы хранят опасные знания.", "Sealed halls preserve dangerous knowledge.", 35000, "✧"),
    RpgLocation("starsea", "Море звёзд", "Sea of Stars", "Последний маршрут ведёт за край карты.", "The final route reaches beyond the map.", 70000, "✦")
)
private fun loadRpg(p: SharedPreferences): RpgProfile = try {
    val o = JSONObject(p.getString("rpg_profile_v1", "{}") ?: "{}")
    fun stringMap(key: String): Map<String, String> { val x=o.optJSONObject(key) ?: JSONObject(); return x.keys().asSequence().associateWith { x.optString(it) } }
    fun intMap(key: String): Map<String, Int> { val x=o.optJSONObject(key) ?: JSONObject(); return x.keys().asSequence().associateWith { x.optInt(it) } }
    val inv=o.optJSONArray("inventory") ?: JSONArray()
    RpgProfile(
        o.optInt("strength",2), o.optInt("intellect",2), o.optInt("vitality",2), o.optInt("agility",2),
        o.optInt("spentPoints",0), o.optInt("gold",80), o.optInt("crystals",0), o.optString("location","crossroads"),
        o.optBoolean("expedition",false), o.optInt("encounter",0), o.optInt("storyStep",0),
        (0 until inv.length()).map { inv.optString(it) }.filter { id -> rpgItems.any { it.id==id } },
        stringMap("equipped"), o.optString("portrait", "mage"), intMap("disciplineXp").ifEmpty { RpgProfile().disciplineXp }
    )
} catch (_: Exception) { RpgProfile() }
private fun saveRpg(p: SharedPreferences, s: RpgProfile) {
    val o=JSONObject().put("strength",s.strength).put("intellect",s.intellect).put("vitality",s.vitality)
        .put("agility",s.agility).put("spentPoints",s.spentPoints).put("gold",s.gold).put("crystals",s.crystals)
        .put("location",s.location).put("expedition",s.expedition).put("encounter",s.encounter).put("storyStep",s.storyStep).put("portrait",s.portrait)
    val inv=JSONArray(); s.inventory.forEach { inv.put(it) }; o.put("inventory",inv)
    val eq=JSONObject(); s.equipped.forEach { (k,v)->eq.put(k,v) }; o.put("equipped",eq)
    val dx=JSONObject(); s.disciplineXp.forEach { (k,v)->dx.put(k,v) }; o.put("disciplineXp",dx)
    p.edit().putString("rpg_profile_v1",o.toString()).apply()
}

@Composable
internal fun RpgEngineScreen(
    context: android.content.Context, tr: (String,String)->String, section: String, hero: String,
    level: Int, xp: Int, mana: Int, steps: Int, worldMeters: Long,
    quests: List<Entry> = emptyList(), onAddQuest: ()->Unit = {}, onQuestToggle: (Entry)->Unit = {},
    onQuestRemove: (Entry)->Unit = {}, onManaChange: (Int)->Unit = {}, onXpReward: (Int)->Unit = {}
) {
    val prefs = remember(context) { context.getSharedPreferences("arcana_v2", android.content.Context.MODE_PRIVATE) }
    var profile by remember { mutableStateOf(loadRpg(prefs)) }
    var showPortraitPicker by remember { mutableStateOf(false) }
    fun update(next: RpgProfile) { profile=next; saveRpg(prefs,next) }
    fun item(id: String) = rpgItems.firstOrNull { it.id==id }
    val unlocked = rpgLocations.filter { worldMeters >= it.meters }
    val selectedLocation = rpgLocations.firstOrNull { it.id==profile.location } ?: rpgLocations.first()
    val pointPool = (level - 1 - profile.spentPoints).coerceAtLeast(0)
    val attack = profile.strength + profile.intellect + profile.equipped.values.sumOf { item(it)?.attack ?: 0 }
    val defense = profile.vitality + profile.agility + profile.equipped.values.sumOf { item(it)?.defense ?: 0 }
    val disciplines = listOf("Arcana","Alchemy","Exploration","Wisdom","Crafting","Companionship")
    val storyNames = listOf(tr("Следы на старой дороге","Tracks on the Old Road"),tr("Голоса под корнями","Voices Beneath the Roots"),tr("Осколок атласа","Atlas Shard"))
    LazyColumn(Modifier.fillMaxSize(), contentPadding=PaddingValues(18.dp), verticalArrangement=Arrangement.spacedBy(13.dp)) {
        if (section=="character") {
            item { RpgTitle(tr("ПЕРСОНАЖ И СНАРЯЖЕНИЕ","CHARACTER & GEAR"),tr("Путь героя","The hero's path")) }
            item { RpgPanel {
                Row(verticalAlignment=Alignment.CenterVertically) {
                    Box(Modifier.size(76.dp).background(Color(0xFF342A49),CircleShape).border(1.dp,Color(0xFFD2B477),CircleShape).clickable { showPortraitPicker=true },contentAlignment=Alignment.Center) { Icon(when(profile.portrait){"ranger"->Icons.Rounded.Nature;"guardian"->Icons.Rounded.Shield;"scholar"->Icons.Rounded.AutoStories;"seer"->Icons.Rounded.Visibility;else->Icons.Rounded.AutoAwesome},null,tint=Color(0xFFD2B477),modifier=Modifier.size(48.dp)) }
                    Spacer(Modifier.width(14.dp)); Column(Modifier.weight(1f)) {
                        Text(hero,color=Color(0xFFF2EDE3),fontSize=22.sp,fontWeight=FontWeight.Bold)
                        Text(tr("Странник арканы","Arcane Wanderer"),color=Color(0xFFB8A2E8))
                        Text(tr("Уровень","Level")+" $level · $xp XP",color=Color(0xFFD2B477),fontSize=12.sp)
                    }
                }
                Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { RpgMetric(tr("АТАКА","ATTACK"),attack.toString(),Modifier.weight(1f)); RpgMetric(tr("ЗАЩИТА","DEFENCE"),defense.toString(),Modifier.weight(1f)); RpgMetric(tr("МАНА","MANA"),"$mana",Modifier.weight(1f)) }
            } }
            item { RpgPanel {
                Text(tr("ХАРАКТЕРИСТИКИ","ATTRIBUTES"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                Text(tr("Очки развития: $pointPool","Attribute points: $pointPool"),color=Color(0xFFB8A2E8),fontSize=12.sp)
                listOf(Triple("strength",tr("Сила","Strength"),profile.strength),Triple("intellect",tr("Интеллект","Intellect"),profile.intellect),Triple("vitality",tr("Живучесть","Vitality"),profile.vitality),Triple("agility",tr("Ловкость","Agility"),profile.agility)).forEach { (key,label,value) ->
                    Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically) {
                        Text(label,color=Color(0xFFF2EDE3),modifier=Modifier.weight(1f))
                        Text(value.toString(),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                        IconButton(enabled=pointPool>0,onClick={
                            update(when(key){"strength"->profile.copy(strength=value+1,spentPoints=profile.spentPoints+1);"intellect"->profile.copy(intellect=value+1,spentPoints=profile.spentPoints+1);"vitality"->profile.copy(vitality=value+1,spentPoints=profile.spentPoints+1);else->profile.copy(agility=value+1,spentPoints=profile.spentPoints+1)})
                        }) { Icon(Icons.Rounded.AddCircle,null,tint=if(pointPool>0) Color(0xFFD2B477) else Color.Gray) }
                    }
                }
                Text(tr("Новое очко характеристики даётся за каждый достигнутый уровень.","Earn one attribute point each time you reach a new level."),color=Color(0xFFAAA2B8),fontSize=11.sp)
            } }
            item { RpgPanel {
                Text(tr("ШКОЛЫ РАЗВИТИЯ","DISCIPLINES"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                disciplines.forEach { d ->
                    val value=profile.disciplineXp[d] ?: 0
                    Column(verticalArrangement=Arrangement.spacedBy(4.dp)) {
                        Row(horizontalArrangement=Arrangement.SpaceBetween,modifier=Modifier.fillMaxWidth()) { Text(d,color=Color(0xFFF2EDE3)); Text("Lv. ${value/100+1} · $value XP",color=Color(0xFFB8A2E8),fontSize=11.sp) }
                        LinearProgressIndicator(progress={ (value%100)/100f },modifier=Modifier.fillMaxWidth(),color=Color(0xFFB8A2E8),trackColor=Color(0xFF342A49))
                    }
                }
                Text(tr("Опыт школ начисляется за игровые действия и исследования.","Discipline XP is earned through expeditions and exploration."),color=Color(0xFFAAA2B8),fontSize=11.sp)
            } }
            item { RpgPanel {
                Text(tr("ЭКИПИРОВКА","EQUIPMENT"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                listOf("weapon","armor","charm").forEach { slot ->
                    val equipped=profile.equipped[slot]
                    Row(Modifier.fillMaxWidth().padding(vertical=4.dp),verticalAlignment=Alignment.CenterVertically) {
                        Text(tr(when(slot){"weapon"->"Оружие";"armor"->"Броня";else->"Талисман"},when(slot){"weapon"->"Weapon";"armor"->"Armour";else->"Charm"}),color=Color(0xFFAAA2B8),modifier=Modifier.weight(1f))
                        Text(equipped?.let { item(it)?.let { x->if(tr("ru","en")=="ru") x.nameRu else x.nameEn } } ?: "—",color=Color(0xFFF2EDE3),fontSize=12.sp)
                    }
                }
            } }
            item { RpgPanel {
                Text(tr("РЮКЗАК · ${profile.inventory.size}","INVENTORY · ${profile.inventory.size}"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                if(profile.inventory.isEmpty()) Text(tr("Рюкзак пуст. Исследуй мир, чтобы найти предметы.","Your bag is empty. Explore to find items."),color=Color(0xFFAAA2B8),fontSize=12.sp)
                profile.inventory.distinct().forEach { id ->
                    val it=item(id) ?: return@forEach
                    val count=profile.inventory.count { x->x==id }
                    Row(Modifier.fillMaxWidth().padding(vertical=5.dp),verticalAlignment=Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(if(tr("ru","en")=="ru") it.nameRu else it.nameEn,color=rarityColor(it.rarity),fontWeight=FontWeight.SemiBold)
                            Text("${it.rarity} · ${it.slot} · ×$count",color=Color(0xFFAAA2B8),fontSize=10.sp)
                        }
                        if(it.slot in listOf("weapon","armor","charm")) TextButton(onClick={update(profile.copy(equipped=profile.equipped+ (it.slot to id)))}) { Text(tr("Надеть","Equip"),color=Color(0xFFD2B477)) }
                        if(it.id=="healing_potion") TextButton(onClick={ if(count>0 && mana<100){update(profile.copy(inventory=profile.inventory.toMutableList().also{xs->xs.remove(id)},gold=profile.gold));onManaChange((mana+30).coerceAtMost(100))} }) { Text(tr("Использовать","Use"),color=Color(0xFFB8A2E8)) }
                    }
                }
            } }
            item { RpgPanel {
                Text(tr("РЕСУРСЫ","RESOURCES"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                Row(horizontalArrangement=Arrangement.spacedBy(10.dp)) { RpgMetric(tr("ЗОЛОТО","GOLD"),"◈ ${profile.gold}",Modifier.weight(1f)); RpgMetric(tr("КРИСТАЛЛЫ","CRYSTALS"),"✧ ${profile.crystals}",Modifier.weight(1f)) }
            } }
        } else {
            item { RpgTitle(tr("АТЛАС МИРОВ","WORLD ATLAS"),tr("Исследуй неизведанное","Explore the unknown")) }
            item { RpgPanel {
                Text("THE SHATTERED ATLAS",color=Color(0xFFD2B477),fontWeight=FontWeight.Bold,letterSpacing=1.5.sp)
                Text(tr("Путь по реальному миру","Your real-world journey"),color=Color(0xFFF2EDE3),fontSize=19.sp,fontWeight=FontWeight.Bold)
                Text("%.2f km".format(worldMeters/1000.0),color=Color(0xFFD2B477),fontSize=30.sp,fontWeight=FontWeight.Bold)
                Text(tr("Сегодня: %,d шагов · 0,75 м за шаг","Today: %,d steps · 0.75 m per step").format(steps),color=Color(0xFFAAA2B8),fontSize=11.sp)
                Text(tr("Пройденное расстояние открывает новые области карты. Прогресс сохраняется.","Walking distance unlocks new regions. Progress is persistent."),color=Color(0xFFAAA2B8),fontSize=11.sp)
            } }
            item { RpgPanel {
                Text(tr("ОБЛАСТИ АТЛАСА","ATLAS REGIONS"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                rpgLocations.forEach { loc ->
                    val open=worldMeters>=loc.meters
                    val selected=profile.location==loc.id
                    Row(Modifier.fillMaxWidth().padding(vertical=6.dp).background(if(selected) Color(0xFF3B304D) else Color.Transparent,RoundedCornerShape(12.dp)).clickable(enabled=open){update(profile.copy(location=loc.id))}.padding(10.dp),verticalAlignment=Alignment.CenterVertically) {
                        Text(loc.icon,color=if(open) Color(0xFFD2B477) else Color.Gray,fontSize=23.sp)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(if(tr("ru","en")=="ru") loc.ru else loc.en,color=if(open) Color(0xFFF2EDE3) else Color.Gray,fontWeight=FontWeight.SemiBold)
                            Text(if(tr("ru","en")=="ru") loc.detailRu else loc.detailEn,color=Color(0xFFAAA2B8),fontSize=10.sp)
                            Text(if(open) tr("Открыто","Unlocked") else tr("Нужно расстояние: %.1f км","Requires %.1f km").format(loc.meters/1000.0),color=if(open) Color(0xFFB8A2E8) else Color.Gray,fontSize=10.sp)
                        }
                        Icon(if(open) Icons.Rounded.CheckCircle else Icons.Rounded.Lock,null,tint=if(open) Color(0xFFD2B477) else Color.Gray)
                    }
                }
                Text(tr("Выбрано: ","Selected: ")+(if(tr("ru","en")=="ru") selectedLocation.ru else selectedLocation.en),color=Color(0xFFB8A2E8),fontSize=11.sp)
            } }
            item { RpgPanel {
                Text(tr("ЭКСПЕДИЦИЯ","EXPEDITION"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                Text(if(profile.expedition) tr("Активная экспедиция · встреча ${profile.encounter+1} из 3","Expedition active · encounter ${profile.encounter+1} of 3") else tr("Три встречи отделяют тебя от фрагмента атласа.","Three encounters stand between you and an Atlas Shard."),color=Color(0xFFF2EDE3))
                LinearProgressIndicator(progress={profile.encounter/3f},modifier=Modifier.fillMaxWidth(),color=Color(0xFFD2B477),trackColor=Color(0xFF342A49))
                if(!profile.expedition) Button(onClick={ if(mana>=10){onManaChange(mana-10);update(profile.copy(expedition=true,encounter=0))} },enabled=mana>=10,colors=ButtonDefaults.buttonColors(containerColor=Color(0xFFD2B477),contentColor=Color(0xFF100D1B))) { Text(tr("Начать · 10 маны","Begin · 10 mana")) }
                else {
                    Text(tr(listOf("На тропе появляется дикий страж.","Из чащи доносится древний шёпот.","Перед тобой мерцает осколок атласа.")[profile.encounter.coerceIn(0,2)],listOf("A wild guardian blocks the trail.","An ancient whisper rises from the woods.","An Atlas Shard glimmers ahead.")[profile.encounter.coerceIn(0,2)]),color=Color(0xFFB8A2E8),fontSize=12.sp)
                    Button(onClick={
                        val power=attack+defense
                        val difficulty=listOf(9,12,15)[profile.encounter.coerceIn(0,2)]
                        val success=power+level*2>=difficulty
                        if(success) {
                            val next=profile.encounter+1
                            val drop=if(next==3) "star_charm" else if(next==2) "ore" else "herb"
                            val newInventory=profile.inventory+listOf(drop)+(if(next==3) listOf("ember_blade") else emptyList())
                            val newStep=if(next==3) (profile.storyStep+1).coerceAtMost(3) else profile.storyStep
                            update(profile.copy(gold=profile.gold+listOf(20,30,60)[profile.encounter.coerceIn(0,2)],crystals=profile.crystals+(if(next==3) 1 else 0),inventory=newInventory,encounter=if(next==3) 0 else next,expedition=next!=3,storyStep=newStep,disciplineXp=profile.disciplineXp+("Exploration" to ((profile.disciplineXp["Exploration"]?:0)+35))))
                            onXpReward(if(next==3) 60 else 20)
                            if(next==3) onManaChange((mana+5).coerceAtMost(100))
                        } else {
                            update(profile.copy(gold=(profile.gold-5).coerceAtLeast(0),expedition=false,encounter=0))
                        }
                    },colors=ButtonDefaults.buttonColors(containerColor=Color(0xFFD2B477),contentColor=Color(0xFF100D1B))) { Text(tr("Разрешить встречу","Resolve encounter")) }
                    Text(tr("Сила: ${attack+defense+level*2} · Сложность: ${listOf(9,13,17)[profile.encounter.coerceIn(0,2)]}","Power: ${attack+defense+level*2} · Difficulty: ${listOf(9,13,17)[profile.encounter.coerceIn(0,2)]}"),color=Color(0xFFAAA2B8),fontSize=10.sp)
                }
                Text(tr("Цепочка сюжета","Story chain")+": ${profile.storyStep}/3",color=Color(0xFFD2B477),fontSize=12.sp)
                Text(storyNames[profile.storyStep.coerceIn(0,2)],color=Color(0xFFAAA2B8),fontSize=11.sp)
            } }
            item { Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically) { Text(tr("ТВОИ КВЕСТЫ","YOUR QUESTS"),color=Color(0xFFF2EDE3),fontWeight=FontWeight.Bold); TextButton(onClick=onAddQuest){Text("+ "+tr("Квест","Quest"),color=Color(0xFFD2B477))} } }
            if(quests.isEmpty()) item { Text(tr("Пока нет личных квестов.","No personal quests yet."),color=Color(0xFFAAA2B8),fontSize=12.sp) }
            items(quests,key={it.id}) { e -> Row(Modifier.fillMaxWidth().background(Color(0xFF1D192B),RoundedCornerShape(12.dp)).padding(8.dp),verticalAlignment=Alignment.CenterVertically) { Checkbox(checked=e.done,onCheckedChange={onQuestToggle(e)},colors=CheckboxDefaults.colors(checkedColor=Color(0xFFD2B477))); Text(e.title,color=Color(0xFFF2EDE3),modifier=Modifier.weight(1f)); IconButton(onClick={onQuestRemove(e)}){Icon(Icons.Rounded.DeleteOutline,null,tint=Color(0xFFAAA2B8))} } }
            item { RpgPanel {
                Text(tr("ТОРГОВЕЦ У ПЕРЕКРЁСТКА","CROSSROADS MERCHANT"),color=Color(0xFFD2B477),fontWeight=FontWeight.Bold)
                Text(tr("Покупай снаряжение и расходники за золото, найденное в экспедициях.","Buy gear and supplies with gold earned on expeditions."),color=Color(0xFFAAA2B8),fontSize=11.sp)
                rpgItems.filter { it.price>0 && it.slot!="material" }.forEach { it ->
                    Row(Modifier.fillMaxWidth().padding(vertical=4.dp),verticalAlignment=Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) { Text(if(tr("ru","en")=="ru") it.nameRu else it.nameEn,color=rarityColor(it.rarity)); Text("${it.rarity} · ${it.price} ◈",color=Color(0xFFAAA2B8),fontSize=10.sp) }
                        TextButton(enabled=profile.gold>=it.price && !profile.inventory.contains(it.id),onClick={update(profile.copy(gold=profile.gold-it.price,inventory=profile.inventory+it.id))}){Text(tr("Купить","Buy"),color=Color(0xFFD2B477))}
                    }
                }
                Text(tr("Рецепт: 2 лунные травы + 1 руда → зелье восстановления.","Recipe: 2 Moon Herbs + 1 Ore → Healing Potion."),color=Color(0xFFB8A2E8),fontSize=11.sp)
                Button(enabled=profile.inventory.count{it=="herb"}>=2 && profile.inventory.contains("ore"),onClick={
                    val inv=profile.inventory.toMutableList(); repeat(2){inv.remove("herb")};inv.remove("ore");inv.add("healing_potion");update(profile.copy(inventory=inv))
                },colors=ButtonDefaults.buttonColors(containerColor=Color(0xFF342A49),contentColor=Color(0xFFF2EDE3))) { Text(tr("Сварить зелье","Craft potion")) }
            } }
        }
    }
    if(showPortraitPicker) AlertDialog(
        onDismissRequest={showPortraitPicker=false},
        containerColor=Color(0xFF211B30),
        title={Text(tr("Образ героя","Hero portrait"),color=Color(0xFFF2EDE3))},
        text={Column(verticalArrangement=Arrangement.spacedBy(8.dp)) {
            Text(tr("Выбери символ своего пути. Выбор сохраняется на устройстве.","Choose a symbol for your path. Your choice is saved on this device."),color=Color(0xFFAAA2B8),fontSize=12.sp)
            listOf("mage" to tr("Маг","Mage"),"ranger" to tr("Следопыт","Ranger"),"guardian" to tr("Страж","Guardian"),"scholar" to tr("Учёный","Scholar"),"seer" to tr("Провидец","Seer")).forEach { (id,label) ->
                Row(Modifier.fillMaxWidth().background(if(profile.portrait==id) Color(0xFF3B304D) else Color.Transparent,RoundedCornerShape(10.dp)).clickable { update(profile.copy(portrait=id)); showPortraitPicker=false }.padding(10.dp),verticalAlignment=Alignment.CenterVertically) {
                    Icon(when(id){"ranger"->Icons.Rounded.Nature;"guardian"->Icons.Rounded.Shield;"scholar"->Icons.Rounded.AutoStories;"seer"->Icons.Rounded.Visibility;else->Icons.Rounded.AutoAwesome},null,tint=Color(0xFFD2B477))
                    Spacer(Modifier.width(12.dp)); Text(label,color=Color(0xFFF2EDE3)); Spacer(Modifier.weight(1f)); if(profile.portrait==id) Icon(Icons.Rounded.Check,null,tint=Color(0xFFD2B477))
                }
            }
        }},
        confirmButton={TextButton(onClick={showPortraitPicker=false}){Text(tr("Готово","Done"),color=Color(0xFFD2B477))}}
    )
}

@Composable private fun RpgTitle(kicker:String,heading:String) {
    Column(Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(Color(0xFF352941),Color(0xFF211B30),Color(0xFF30243D))),RoundedCornerShape(20.dp)).border(1.dp,Color(0xFF665477),RoundedCornerShape(20.dp)).padding(horizontal=18.dp,vertical=17.dp),verticalArrangement=Arrangement.spacedBy(7.dp)) {
        Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(8.dp)) {
            Box(Modifier.width(22.dp).height(1.dp).background(Color(0xFFD2B477)))
            Text(kicker,color=Color(0xFFE0C48D),fontSize=9.sp,letterSpacing=2.2.sp,fontWeight=FontWeight.Bold)
            Box(Modifier.width(22.dp).height(1.dp).background(Color(0xFFD2B477).copy(alpha=.55f)))
        }
        Text(heading,color=Color(0xFFFFF3DF),fontSize=25.sp,fontWeight=FontWeight.Bold)
        Text("✦     ·     ✧     ·     ✦",color=Color(0xFFB69BCF),fontSize=12.sp,letterSpacing=3.sp)
    }
}
@Composable private fun RpgPanel(content:@Composable ColumnScope.()->Unit) {
    Column(Modifier.fillMaxWidth().background(Brush.verticalGradient(listOf(Color(0xFF30263F),Color(0xFF211B30),Color(0xFF1C1828))),RoundedCornerShape(20.dp)).border(1.dp,Color(0xFF695779),RoundedCornerShape(20.dp)).padding(16.dp),verticalArrangement=Arrangement.spacedBy(10.dp),content=content)
}
@Composable private fun RpgMetric(label:String,value:String,modifier:Modifier) {
    Column(modifier.background(Brush.verticalGradient(listOf(Color(0xFF40334F),Color(0xFF292238))),RoundedCornerShape(14.dp)).border(1.dp,Color(0xFF594968),RoundedCornerShape(14.dp)).padding(11.dp)) { Text(value,color=Color(0xFFE3C58E),fontSize=19.sp,fontWeight=FontWeight.Bold);Text(label,color=Color(0xFFC0B4CA),fontSize=9.sp,letterSpacing=1.sp) }
}
private fun rarityColor(rarity:String):Color = when(rarity) { "Uncommon"->Color(0xFF8CCB9A); "Rare"->Color(0xFF86B8F2); "Epic"->Color(0xFFC59AF2); "Legendary"->Color(0xFFE9B85D); else->Color(0xFFDDD5C8) }
