package com.arcana.grimoire

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.app.Activity
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import org.json.JSONArray
import org.json.JSONObject

private val Ink = Color(0xFF100D1B)
private val Panel = Color(0xFF1D192B)
private val Raised = Color(0xFF2A2440)
private val Gold = Color(0xFFD2B477)
private val Violet = Color(0xFFB8A2E8)
private val TextMain = Color(0xFFF2EDE3)
private val TextMuted = Color(0xFFAAA2B8)

data class Entry(val id: Long, val title: String, val done: Boolean = false, val kind: String = "task", val category: String = "Personal", val priority: String = "Normal", val dueDate: String = "", val recurrence: String = "None")
data class Goal(val id: Long, val title: String, val target: Int, val current: Int = 0, val unit: String = "times", val rewardClaimed: Boolean = false)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { Arcana(this) } }
}

@Composable
private fun Arcana(context: Context) {
    val p = remember { context.getSharedPreferences("arcana_v2", Context.MODE_PRIVATE) }
    var ru by remember { mutableStateOf(p.getBoolean("ru", true)) }
    var tab by remember { mutableIntStateOf(0) }
    var hero by remember { mutableStateOf(p.getString("hero", "Aether") ?: "Aether") }
    var xp by remember { mutableIntStateOf(p.getInt("xp", 0)) }
    var mana by remember { mutableIntStateOf(p.getInt("mana", 100)) }
    val todayKey = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
    var entries by remember { mutableStateOf(readEntries(p).map { entry -> if (entry.kind == "habit" && p.getString("habitDoneDate:${entry.id}", "") != todayKey) entry.copy(done = false) else entry }) }
    var goals by remember { mutableStateOf(readGoals(p)) }
    var backupToRestore by remember { mutableStateOf<String?>(null) }
    var notes by remember { mutableStateOf(p.getString("notes", "") ?: "") }
    var addKind by remember { mutableStateOf("task") }
    var dialog by remember { mutableStateOf(false) }
    var editingEntry by remember { mutableStateOf<Entry?>(null) }
    var draft by remember { mutableStateOf("") }
    var draftCategory by remember { mutableStateOf("Personal") }
    var draftPriority by remember { mutableStateOf("Normal") }
    var draftDueDate by remember { mutableStateOf("") }
    var draftRecurrence by remember { mutableStateOf("None") }
    var focusMinutes by remember { mutableIntStateOf(p.getInt("focus", 25)) }
    var focusStart by remember { mutableLongStateOf(p.getLong("focusStart", 0L)) }
    var now by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var stepsDialog by remember { mutableStateOf(false) }
    var stepsDraft by remember { mutableStateOf("") }
    var manualSteps by remember { mutableIntStateOf(p.getInt("manualSteps:" + todayKey, 0)) }
    var worldMeters by remember { mutableLongStateOf(p.getLong("worldMeters", 0L)) }
    var soundEffectsOn by remember { mutableStateOf(p.getBoolean("soundEffectsOn", true)) }
    val sound = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 45) }
    DisposableEffect(sound) { onDispose { sound.release() } }
    fun playUiSound() { if (soundEffectsOn) sound.startTone(ToneGenerator.TONE_PROP_ACK, 90) }
    fun playRewardSound() { if (soundEffectsOn) sound.startTone(ToneGenerator.TONE_PROP_BEEP2, 150) }
    val tr: (String, String) -> String = { a, b -> if (ru) a else b }
    val exportBackup = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri: Uri? ->
        if (uri != null) runCatching {
            context.contentResolver.openOutputStream(uri)?.bufferedWriter()?.use { it.write(backupPreferences(p)) }
        }
    }
    val importBackup = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) runCatching {
            val content = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
            if (!content.isNullOrBlank()) { JSONObject(content); backupToRestore = content }
        }
    }
    val level = xp / 100 + 1
    fun persist(list: List<Entry>) { p.edit().putString("entries", writeEntries(list)).apply() }
    fun award(amount: Int) { xp = (xp + amount).coerceAtLeast(0); p.edit().putInt("xp", xp).apply() }
    fun removeEntry(e: Entry) { entries = entries.filterNot { it.id == e.id }; persist(entries); playUiSound() }
    fun editEntry(e: Entry) { editingEntry = e; addKind = e.kind; draft = e.title; draftCategory = e.category; draftPriority = e.priority; draftDueDate = e.dueDate; draftRecurrence = if (e.recurrence == "None") "Daily" else e.recurrence; dialog = true }
    fun toggleEntry(e: Entry) {
        val completing = !e.done
        entries = entries.map { if (it.id == e.id) it.copy(done = completing) else it }
        persist(entries)
        playUiSound()
        if (completing) {
            val rewardKey = if (e.kind == "habit") "rewarded:${e.id}:$todayKey" else "rewarded:${e.id}:once"
            if (!p.getBoolean(rewardKey, false)) {
                val reward = when (e.kind) { "habit" -> 5; "quest" -> 20; else -> 10 }
                award(reward)
                p.edit().putBoolean(rewardKey, true).apply()
                playRewardSound()
            }
            recordCompletionDate(p, e.id, todayKey)
            if (e.kind == "habit") p.edit().putString("habitDoneDate:${e.id}", todayKey).apply()
        } else if (e.kind == "habit") {
            // Unchecking changes today's visible state, but never erases the historical completion.
            p.edit().remove("habitDoneDate:${e.id}").apply()
        }
    }

    LaunchedEffect(focusStart) {
        while (focusStart > 0L) { now = System.currentTimeMillis(); delay(1000) }
    }
    val focusRemaining = if (focusStart > 0L) (focusMinutes * 60 - ((now - focusStart) / 1000).toInt()).coerceAtLeast(0) else focusMinutes * 60
    LaunchedEffect(focusRemaining) {
        if (focusStart > 0L && focusRemaining == 0) {
            focusStart = 0L; p.edit().putLong("focusStart", 0L).apply(); award(25)
        }
    }

    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, secondary = Violet, background = Ink, surface = Panel, onSurface = TextMain)) {
        Scaffold(containerColor = Ink, bottomBar = {
            NavigationBar(containerColor = Panel) {
                val labels = listOf(tr("Сегодня","Today"), tr("Гримуар","Journal"), tr("Мир","World"), tr("Герой","Hero"), tr("Башня","Sanctum"))
                val icons = listOf(Icons.Rounded.Today, Icons.Rounded.MenuBook, Icons.Rounded.Explore, Icons.Rounded.Person, Icons.Rounded.Castle)
                labels.forEachIndexed { i, label ->
                    NavigationBarItem(selected = tab == i, onClick = { tab = i }, icon = { Icon(icons[i], null) }, label = { Text(label, fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Gold, selectedTextColor = Gold, indicatorColor = Raised, unselectedIconColor = TextMuted, unselectedTextColor = TextMuted))
                }
            }
        }) { pad ->
            Column(Modifier.fillMaxSize().padding(pad)) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("ARCANA", color = Gold, fontWeight = FontWeight.Black, letterSpacing = 4.sp, fontSize = 18.sp)
                        Text("THE LIVING GRIMOIRE", color = TextMuted, letterSpacing = 2.sp, fontSize = 9.sp)
                    }
                    TextButton(onClick = { ru = !ru; p.edit().putBoolean("ru", ru).apply() }) { Text(if (ru) "RU / EN" else "EN / RU", color = Gold) }
                }
                when (tab) {
                    0 -> Today(tr, hero, level, xp, entries, goals, onGoalsChange = { goals = it; p.edit().putString("goals", writeGoals(it)).apply() }, onGoalReward = { award(it); playRewardSound() }, focusRemaining, focusStart > 0L, manualSteps, onManualSteps = { stepsDialog = true; stepsDraft = manualSteps.toString() },
                        onToggle = { e -> toggleEntry(e) }, onRemove = { e -> removeEntry(e) },
                        onAdd = { editingEntry = null; addKind = "task"; draft = ""; draftCategory = "Personal"; draftPriority = "Normal"; draftDueDate = ""; draftRecurrence = "None"; dialog = true }, onEdit = { editEntry(it) },
                        onFocus = { playUiSound(); if (focusStart == 0L) { focusStart = System.currentTimeMillis(); p.edit().putLong("focusStart", focusStart).apply() } else { focusStart = 0L; p.edit().putLong("focusStart", 0L).apply() } })
                    1 -> Journal(tr, notes, { notes = it; p.edit().putString("notes", it).apply() }, entries, activityHistory = entries.associate { it.id to readCompletionDates(p, it.id) }, onToggle = { e -> toggleEntry(e) }, onRemove = { e -> removeEntry(e) }, onAdd = { editingEntry = null; addKind = "habit"; draft = ""; draftCategory = "Personal"; draftPriority = "Normal"; draftDueDate = ""; draftRecurrence = "Daily"; dialog = true }, onEdit = { editEntry(it) })
                    2 -> RpgEngineScreen(context, tr, "world", hero, level, xp, mana, manualSteps, worldMeters, quests = entries.filter { it.kind == "quest" }, onAddQuest = { addKind = "quest"; draft = ""; draftCategory = "Adventure"; draftPriority = "Normal"; draftDueDate = ""; draftRecurrence = "None"; dialog = true }, onQuestToggle = { e -> toggleEntry(e) }, onQuestRemove = { e -> removeEntry(e) }, onManaChange = { mana = it; p.edit().putInt("mana", it).apply() }, onXpReward = { award(it) })
                    3 -> RpgEngineScreen(context, tr, "character", hero, level, xp, mana, manualSteps, worldMeters, onManaChange = { mana = it; p.edit().putInt("mana", it).apply() }, onXpReward = { award(it) })
                    else -> Sanctum(tr, mana, { mana = (mana + 10).coerceAtMost(100); p.edit().putInt("mana", mana).apply() }, soundEffectsOn, { soundEffectsOn = it; p.edit().putBoolean("soundEffectsOn", it).apply(); if (it) sound.startTone(ToneGenerator.TONE_PROP_ACK, 90) }, tr("Мастерская","Workshop"), onExportBackup = { exportBackup.launch("arcana-backup.json") }, onImportBackup = { importBackup.launch(arrayOf("application/json", "text/json", "text/plain")) })
                }
            }
        }
        if (backupToRestore != null) AlertDialog(
            onDismissRequest = { backupToRestore = null }, containerColor = Panel,
            title = { Text(tr("Восстановить резервную копию?","Restore backup?"), color = TextMain) },
            text = { Text(tr("Текущие данные ARCANA будут заменены данными из выбранной копии.","Current ARCANA data will be replaced by the selected backup."), color = TextMuted) },
            confirmButton = { TextButton(onClick = {
                runCatching { restorePreferences(p, backupToRestore!!); backupToRestore = null; (context as? Activity)?.recreate() }
            }) { Text(tr("Восстановить","Restore"), color = Gold) } },
            dismissButton = { TextButton(onClick = { backupToRestore = null }) { Text(tr("Отмена","Cancel"), color = TextMuted) } }
        )
        if (stepsDialog) {
            AlertDialog(
                onDismissRequest = { stepsDialog = false },
                containerColor = Panel,
                title = { Text(tr("Шаги за сегодня", "Today's steps"), color = TextMain) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(tr("Введи общее количество шагов за сегодня. За каждые 1000 шагов начисляется 10 XP.", "Enter your total steps for today. Every 1,000 steps earns 10 XP."), color = TextMuted, fontSize = 12.sp)
                        OutlinedTextField(
                            value = stepsDraft,
                            onValueChange = { stepsDraft = it.filter(Char::isDigit).take(7) },
                            singleLine = true,
                            label = { Text(tr("Количество шагов", "Step count")) }
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = {
                        val updated = stepsDraft.toIntOrNull()?.coerceIn(0, 200000)
                        if (updated != null) {
                            val maxKey = "manualStepsMax:" + todayKey
                            val previousMax = p.getInt(maxKey, 0)
                            val newMax = maxOf(previousMax, updated)
                            worldMeters += ((newMax - previousMax) * 0.75).toLong()
                            val milestoneKey = "manualStepMilestones:" + todayKey
                            val oldMilestones = p.getInt(milestoneKey, 0)
                            val newMilestones = newMax / 1000
                            if (newMilestones > oldMilestones) award((newMilestones - oldMilestones) * 10)
                            manualSteps = updated
                            if (newMilestones > oldMilestones) playRewardSound() else playUiSound()
                            p.edit().putInt("manualSteps:" + todayKey, updated)
                                .putInt(maxKey, newMax)
                                .putLong("worldMeters", worldMeters)
                                .putInt(milestoneKey, maxOf(oldMilestones, newMilestones)).apply()
                        }
                        stepsDialog = false
                    }) { Text(tr("Сохранить", "Save"), color = Gold) }
                },
                dismissButton = { TextButton(onClick = { stepsDialog = false }) { Text(tr("Отмена", "Cancel"), color = TextMuted) } }
            )
        }
        if (dialog) {
            AlertDialog(onDismissRequest = { dialog = false }, containerColor = Panel,
                title = { Text(if (editingEntry != null) tr("Редактировать запись","Edit entry") else when(addKind) { "habit" -> tr("Новая привычка","New habit"); "quest" -> tr("Новый квест","New quest"); else -> tr("Новая задача","New task") }, color = TextMain) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = draft, onValueChange = { draft = it }, singleLine = true, label = { Text(tr("Название","Title")) })
                        OutlinedTextField(value = draftCategory, onValueChange = { draftCategory = it.take(24) }, singleLine = true, label = { Text(tr("Категория","Category")) })
                        Text(tr("Приоритет","Priority"), color = TextMuted, fontSize = 12.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            listOf("Low","Normal","High").forEach { value ->
                                FilterChip(selected = draftPriority == value, onClick = { draftPriority = value }, label = { Text(tr(when(value){"Low"->"Низкий";"High"->"Высокий";else->"Обычный"},value)) })
                            }
                        }
                        OutlinedTextField(value = draftDueDate, onValueChange = { v -> draftDueDate = v.filter { it.isDigit() || it == '-' }.take(10) }, singleLine = true, label = { Text(tr("Срок (ГГГГ-ММ-ДД)","Due date (YYYY-MM-DD)")) }, placeholder = { Text("2026-12-31") })
                        if (addKind == "habit") {
                            Text(tr("Повторение","Repeat"), color = TextMuted, fontSize = 12.sp)
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                listOf("Daily","Weekdays","Weekly","Custom").forEach { value ->
                                    FilterChip(selected = if (value == "Custom") draftRecurrence.startsWith("Custom:") else draftRecurrence == value, onClick = { draftRecurrence = if (value == "Custom") "Custom:1,2,3,4,5" else value }, label = { Text(tr(when(value){"Daily"->"Ежедневно";"Weekdays"->"Будни";"Weekly"->"Еженедельно";else->"Свои дни"},when(value){"Custom"->"Custom days";"Weekdays"->"Weekdays";"Daily"->"Daily";else->"Weekly"})) })
                                }
                            }
                            if (draftRecurrence.startsWith("Custom:")) {
                                val selectedDays = draftRecurrence.removePrefix("Custom:").split(",").mapNotNull { it.toIntOrNull() }.toSet()
                                val dayNames = listOf("Пн" to "M","Вт" to "Tu","Ср" to "W","Чт" to "Th","Пт" to "F","Сб" to "Sa","Вс" to "Su")
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                    dayNames.forEachIndexed { index, names ->
                                        FilterChip(selected = index + 1 in selectedDays, onClick = {
                                            val next = if (index + 1 in selectedDays) selectedDays - (index + 1) else selectedDays + (index + 1)
                                            draftRecurrence = "Custom:" + next.sorted().joinToString(",")
                                        }, label = { Text(tr(names.first, names.second), fontSize = 9.sp) })
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = { TextButton(onClick = {
                    val validDate = draftDueDate.isBlank() || runCatching { java.time.LocalDate.parse(draftDueDate); true }.getOrDefault(false)
                    if (draft.isNotBlank() && validDate) {
                        val existing = editingEntry
                        entries = if (existing == null) entries + Entry(System.currentTimeMillis(), draft.trim(), false, addKind, draftCategory.ifBlank { "Personal" }, draftPriority, draftDueDate, if (addKind == "habit") draftRecurrence else "None") else entries.map { current -> if (current.id == existing.id) current.copy(title = draft.trim(), category = draftCategory.ifBlank { "Personal" }, priority = draftPriority, dueDate = draftDueDate, recurrence = if (current.kind == "habit") draftRecurrence else "None") else current }
                        persist(entries)
                        editingEntry = null
                    }
                    dialog = false
                }) { Text(if (editingEntry != null) tr("Сохранить","Save") else tr("Добавить","Add"), color = Gold) } },
                dismissButton = { TextButton(onClick = { dialog = false }) { Text(tr("Отмена","Cancel"), color = TextMuted) } })
        }
    }
}

@Composable
private fun ArcanaIllustratedHeader(tr: (String,String)->String, hero: String, level: Int, xp: Int) {
    val shape = RoundedCornerShape(26.dp)
    Box(
        Modifier.fillMaxWidth().height(252.dp)
            .background(Brush.verticalGradient(listOf(Color(0xFF55446A), Color(0xFF30263F), Color(0xFF171522))), shape)
            .border(1.dp, Color(0xFF9B80A7), shape)
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val w=size.width; val h=size.height
            val moon=androidx.compose.ui.geometry.Offset(w*.78f,h*.34f)
            drawCircle(Color(0xFFE7C98E).copy(alpha=.12f),h*.39f,moon)
            drawCircle(Color(0xFFE9D5A5).copy(alpha=.18f),h*.29f,moon)
            drawCircle(Color(0xFFFFE7B5),h*.155f,moon)
            val stars=listOf(.08f to .20f,.22f to .13f,.39f to .22f,.53f to .12f,.66f to .18f,.91f to .12f,.94f to .34f,.13f to .39f,.47f to .35f)
            stars.forEachIndexed { i,p ->
                val c=androidx.compose.ui.geometry.Offset(w*p.first,h*p.second)
                drawCircle(Color(0xFFFFE9C0).copy(alpha=.75f),if(i%3==0) 2.7f else 1.5f,c)
                if(i%3==0) { drawLine(Color(0xFFFFE9C0).copy(alpha=.42f),androidx.compose.ui.geometry.Offset(c.x-5,c.y),androidx.compose.ui.geometry.Offset(c.x+5,c.y),1f); drawLine(Color(0xFFFFE9C0).copy(alpha=.42f),androidx.compose.ui.geometry.Offset(c.x,c.y-5),androidx.compose.ui.geometry.Offset(c.x,c.y+5),1f) }
            }
            val distant=androidx.compose.ui.graphics.Path().apply {
                moveTo(0f,h*.72f); cubicTo(w*.13f,h*.53f,w*.18f,h*.43f,w*.31f,h*.59f)
                cubicTo(w*.43f,h*.42f,w*.49f,h*.36f,w*.61f,h*.59f)
                cubicTo(w*.76f,h*.44f,w*.84f,h*.51f,w,h*.40f); lineTo(w,h);lineTo(0f,h);close()
            }
            drawPath(distant,Color(0xFF665675))
            val mid=androidx.compose.ui.graphics.Path().apply {
                moveTo(0f,h*.78f); cubicTo(w*.18f,h*.61f,w*.27f,h*.68f,w*.42f,h*.76f)
                cubicTo(w*.58f,h*.60f,w*.68f,h*.69f,w*.79f,h*.73f)
                cubicTo(w*.88f,h*.65f,w*.94f,h*.62f,w,h*.67f);lineTo(w,h);lineTo(0f,h);close()
            }
            drawPath(mid,Color(0xFF3B304C))
            // A storybook tower with a steep roof, lit windows and a small observatory.
            val tx=w*.69f; val base=h*.79f
            val tower=androidx.compose.ui.graphics.Path().apply {
                moveTo(tx,base);lineTo(tx+w*.015f,h*.49f);lineTo(tx+w*.09f,h*.49f);lineTo(tx+w*.105f,base);close()
            }
            drawPath(tower,Color(0xFF211B30))
            val roof=androidx.compose.ui.graphics.Path().apply {
                moveTo(tx-w*.012f,h*.50f);lineTo(tx+w*.052f,h*.405f);lineTo(tx+w*.117f,h*.50f);close()
            }
            drawPath(roof,Color(0xFF171522))
            drawRect(Color(0xFF171522),androidx.compose.ui.geometry.Offset(tx+w*.025f,h*.43f),androidx.compose.ui.geometry.Size(w*.055f,h*.07f))
            drawCircle(Color(0xFFD8B879),5f,androidx.compose.ui.geometry.Offset(tx+w*.052f,h*.57f))
            drawCircle(Color(0xFFD8B879),4f,androidx.compose.ui.geometry.Offset(tx+w*.052f,h*.67f))
            // Foreground fir trees create depth around the tower.
            for(i in 0..8) {
                val x=w*(.04f+i*.105f); val y=h*(.82f+(i%3)*.018f); val s=h*(.11f+(i%2)*.035f)
                val tree=androidx.compose.ui.graphics.Path().apply {
                    moveTo(x,y-s);lineTo(x-s*.34f,y-s*.48f);lineTo(x-s*.18f,y-s*.48f);lineTo(x-s*.48f,y-s*.12f)
                    lineTo(x-s*.20f,y-s*.12f);lineTo(x,y);lineTo(x+s*.20f,y-s*.12f);lineTo(x+s*.48f,y-s*.12f)
                    lineTo(x+s*.18f,y-s*.48f);lineTo(x+s*.34f,y-s*.48f);close()
                }
                drawPath(tree,if(i%2==0) Color(0xFF211D31) else Color(0xFF292239))
            }
            drawLine(Color(0xFFD9BD82).copy(alpha=.65f),androidx.compose.ui.geometry.Offset(w*.05f,h*.91f),androidx.compose.ui.geometry.Offset(w*.95f,h*.91f),1.2f)
        }
        Column(Modifier.align(Alignment.TopStart).padding(20.dp)) {
            Text(tr("ТВОЯ ИСТОРИЯ ПРОДОЛЖАЕТСЯ","YOUR STORY CONTINUES"),color=Color(0xFFFFE9C8),letterSpacing=1.8.sp,fontSize=9.sp)
            Spacer(Modifier.height(8.dp))
            Text(tr("Добро пожаловать,","WELCOME BACK,"),color=Color(0xFFF0E1CD),fontSize=11.sp,letterSpacing=1.3.sp)
            Text(hero,color=Color(0xFFFFF5E4),fontSize=25.sp,fontWeight=FontWeight.Bold)
        }
        Column(Modifier.align(Alignment.BottomStart).fillMaxWidth().padding(horizontal=20.dp,vertical=17.dp)) {
            Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                Text(tr("Уровень","Level")+" $level",color=Gold,fontWeight=FontWeight.SemiBold)
                Text("${xp%100} / 100 XP",color=TextMain,fontSize=11.sp)
            }
            Spacer(Modifier.height(7.dp))
            LinearProgressIndicator(progress={ (xp%100)/100f },modifier=Modifier.fillMaxWidth().height(7.dp),color=Gold,trackColor=Color(0xFF665675))
            Text(tr("Каждое действие меняет этот мир.","Every action shapes this world."),color=Color(0xFFF0E4EE),fontSize=11.sp,modifier=Modifier.padding(top=7.dp))
        }
    }
}
@Composable
private fun Today(tr: (String,String)->String, hero: String, level: Int, xp: Int, entries: List<Entry>, goals: List<Goal>, onGoalsChange: (List<Goal>)->Unit, onGoalReward: (Int)->Unit, remaining: Int, running: Boolean, steps: Int, onManualSteps: ()->Unit, onToggle: (Entry)->Unit, onRemove: (Entry)->Unit, onAdd: ()->Unit, onEdit: (Entry)->Unit, onFocus: ()->Unit) {
    val today = java.time.LocalDate.now()
    val tasks = entries.filter { entry ->
        entry.kind != "quest" && (entry.kind == "habit" || entry.dueDate.isBlank() ||
            runCatching { !java.time.LocalDate.parse(entry.dueDate).isAfter(today) }.getOrDefault(true))
    }.sortedWith(compareBy<Entry> { if (it.dueDate.isBlank()) "9999-12-31" else it.dueDate }.thenBy { when (it.priority) { "High" -> 0; "Normal" -> 1; else -> 2 } })
    val upcoming = entries.filter { entry ->
        entry.kind != "quest" && entry.kind != "habit" && entry.dueDate.isNotBlank() &&
            runCatching { java.time.LocalDate.parse(entry.dueDate).isAfter(today) }.getOrDefault(false)
    }.sortedBy { it.dueDate }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { ArcanaIllustratedHeader(tr, hero, level, xp) }
        item { Row(horizontalArrangement = Arrangement.spacedBy(9.dp)) {
            Stat(Modifier.weight(1f), tasks.count { it.done }.toString(), tr("ГОТОВО","DONE"))
            Stat(Modifier.weight(1f), tasks.count { !it.done }.toString(), tr("АКТИВНО","ACTIVE"))
            Stat(Modifier.weight(1f), entries.count { it.kind == "quest" }.toString(), tr("КВЕСТЫ","QUESTS"))
        } }
        item { GoalSection(tr, goals, onGoalsChange, onGoalReward) }
        item { CardBox {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(tr("ШАГИ СЕГОДНЯ","TODAY'S STEPS"), color = TextMuted, fontSize = 10.sp, letterSpacing = 2.sp)
                    Text("%,d".format(steps), color = Gold, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text(tr("Путь к новым землям","Progress toward new lands"), color = TextMuted, fontSize = 11.sp)
                }
                Button(onClick = onManualSteps, colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)) {
                    Text(tr("Ввести шаги","Enter steps"))
                }
            }
        } }
        item { CardBox {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column { Text(tr("ФОКУС","FOCUS"), color = TextMuted, fontSize = 10.sp, letterSpacing = 2.sp); Text("%02d:%02d".format(remaining / 60, remaining % 60), color = Gold, fontSize = 30.sp, fontWeight = FontWeight.Bold) }
                Button(onClick = onFocus, colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)) { Icon(if (running) Icons.Rounded.Stop else Icons.Rounded.PlayArrow, null); Text(if (running) tr("Стоп","Stop") else tr("Начать","Start")) }
            }
            Text(tr("Сессия фокуса приносит 25 XP.","Complete a focus session to earn 25 XP."), color = TextMuted, fontSize = 11.sp)
        } }
        item { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { Text(tr("ПЛАН НА СЕГОДНЯ","TODAY'S PLAN"), color = TextMain, fontSize = 17.sp, fontWeight = FontWeight.Bold); TextButton(onClick = onAdd) { Text("+ " + tr("Добавить","Add"), color = Gold) } } }
        item { Text(tr("Здесь дела на сегодня: задачи без срока, на сегодня и просроченные. Будущие сроки собраны ниже отдельно.","Today shows undated, due-today and overdue tasks. Future-dated tasks are listed separately below."), color = TextMuted, fontSize = 11.sp) }
        if (tasks.isEmpty()) item { Empty(tr("Добавь первую задачу или привычку.","Add your first task or habit.")) }
        items(tasks, key = { it.id }) { e -> EntryRow(e, tr, { onToggle(e) }, { onRemove(e) }, { onEdit(e) }) }
        if (upcoming.isNotEmpty()) {
            item {
                Text(tr("ДАЛЬШЕ ПО ПЛАНУ","UPCOMING"), color = TextMain, fontSize = 15.sp, fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp))
                Text(tr("Записи с будущей датой не смешиваются с сегодняшними делами.","Items with future due dates stay separate from today's plan."), color = TextMuted, fontSize = 10.sp)
            }
            items(upcoming, key = { "upcoming-${it.id}" }) { e ->
                Row(Modifier.fillMaxWidth().background(Panel.copy(alpha = 0.72f), RoundedCornerShape(14.dp)).padding(start = 14.dp, top = 8.dp, bottom = 8.dp, end = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Event, null, tint = Violet)
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(e.title, color = TextMain, fontSize = 13.sp)
                        Text(e.category, color = TextMuted, fontSize = 9.sp)
                    }
                    Text(e.dueDate, color = Violet, fontSize = 10.sp)
                    IconButton(onClick = { onEdit(e) }) { Icon(Icons.Rounded.Edit, tr("Изменить","Edit"), tint = Violet) }
                }
            }
        }
    }
}


@Composable
private fun GoalSection(tr: (String,String)->String, goals: List<Goal>, onChange: (List<Goal>)->Unit, onReward: (Int)->Unit) {
    var showDialog by remember { mutableStateOf(false) }
    var title by remember { mutableStateOf("") }
    var target by remember { mutableStateOf("10") }
    var unit by remember { mutableStateOf("times") }
    CardBox {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(tr("МОИ ЦЕЛИ","MY GOALS"), color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            TextButton(onClick = { title = ""; target = "10"; unit = "times"; showDialog = true }) { Text("+ " + tr("Цель","Goal"), color = Gold) }
        }
        if (goals.isEmpty()) Text(tr("Добавь измеримую цель и отмечай прогресс.","Add a measurable goal and track your progress."), color = TextMuted, fontSize = 11.sp)
        goals.forEach { goal ->
            Column(Modifier.fillMaxWidth().background(Raised.copy(alpha = 0.45f), RoundedCornerShape(12.dp)).padding(11.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(goal.title, color = TextMain, fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                        Text("${goal.current} / ${goal.target} ${goal.unit}", color = TextMuted, fontSize = 10.sp)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { onChange(goals.map { if (it.id == goal.id) it.copy(current = (it.current - 1).coerceAtLeast(0)) else it }) }, enabled = goal.current > 0) { Icon(Icons.Rounded.Remove, tr("Уменьшить","Decrease"), tint = Violet) }
                        IconButton(onClick = { val next = (goal.current + 1).coerceAtMost(goal.target); val completedNow = next >= goal.target && !goal.rewardClaimed; onChange(goals.map { if (it.id == goal.id) it.copy(current = next, rewardClaimed = it.rewardClaimed || completedNow) else it }); if (completedNow) onReward(50) }, enabled = goal.current < goal.target) { Icon(Icons.Rounded.Add, tr("Увеличить","Increase"), tint = Gold) }
                        IconButton(onClick = { onChange(goals.filterNot { it.id == goal.id }) }) { Icon(Icons.Rounded.DeleteOutline, tr("Удалить","Delete"), tint = TextMuted) }
                    }
                }
                LinearProgressIndicator(progress = { (goal.current.toFloat() / goal.target.coerceAtLeast(1)).coerceIn(0f,1f) }, modifier = Modifier.fillMaxWidth().height(6.dp), color = Gold, trackColor = Panel)
                if (goal.current >= goal.target) Text(if (goal.rewardClaimed) tr("Цель достигнута • награда получена: +50 XP","Goal achieved • reward claimed: +50 XP") else tr("Цель достигнута!","Goal achieved!"), color = Gold, fontSize = 10.sp)
            }
        }
    }
    if (showDialog) AlertDialog(
        onDismissRequest = { showDialog = false }, containerColor = Panel,
        title = { Text(tr("Новая цель","New goal"), color = TextMain) },
        text = { Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(value = title, onValueChange = { title = it }, singleLine = true, label = { Text(tr("Название","Title")) })
            OutlinedTextField(value = target, onValueChange = { target = it.filter(Char::isDigit).take(6) }, singleLine = true, label = { Text(tr("Целевое значение","Target")) })
            OutlinedTextField(value = unit, onValueChange = { unit = it.take(16) }, singleLine = true, label = { Text(tr("Единица измерения","Unit")) })
        } },
        confirmButton = { TextButton(onClick = { val amount = target.toIntOrNull(); if (title.isNotBlank() && amount != null && amount > 0) { onChange(goals + Goal(System.currentTimeMillis(), title.trim(), amount, 0, unit.ifBlank { "times" })); showDialog = false } }) { Text(tr("Добавить","Add"), color = Gold) } },
        dismissButton = { TextButton(onClick = { showDialog = false }) { Text(tr("Отмена","Cancel"), color = TextMuted) } }
    )
}

@Composable private fun Journal(tr: (String,String)->String, notes: String, onNotes: (String)->Unit, entries: List<Entry>, activityHistory: Map<Long,List<String>>, onToggle: (Entry)->Unit, onRemove: (Entry)->Unit, onAdd: ()->Unit, onEdit: (Entry)->Unit) {
    val habits = entries.filter { it.kind == "habit" }
    val habitHistory = activityHistory
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item { Title(tr("ГРИМУАР","JOURNAL"), tr("Записи и привычки","Notes & habits")) }
        item { CardBox { Text(tr("ЛИЧНЫЕ ЗАПИСИ","PERSONAL NOTES"), color = Gold, fontSize = 10.sp, letterSpacing = 2.sp); OutlinedTextField(value = notes, onValueChange = onNotes, modifier = Modifier.fillMaxWidth().heightIn(min = 130.dp), placeholder = { Text(tr("Запиши мысли, идеи и открытия...","Capture thoughts, ideas and discoveries...")) }) } }
        item { CalendarAndAnalytics(tr, entries, activityHistory) }
        item { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) { Text(tr("ПРИВЫЧКИ","HABITS"), color = TextMain, fontWeight = FontWeight.Bold); TextButton(onClick = onAdd) { Text("+ " + tr("Новая","New"), color = Gold) } } }
        if (habits.isEmpty()) item { Empty(tr("Создай привычку, чтобы отслеживать регулярность.","Create a habit to track consistency.")) }
        items(habits, key = { it.id }) { e ->
            EntryRow(e, tr, { onToggle(e) }, { onRemove(e) }, { onEdit(e) })
            val dates = habitHistory[e.id].orEmpty()
            val streak = currentStreak(dates, e.recurrence)
            Row(Modifier.fillMaxWidth().padding(start = 44.dp, end = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(tr("Серия: $streak дн. · ${when { e.recurrence == "Daily" -> "ежедневно"; e.recurrence == "Weekdays" -> "будни"; e.recurrence == "Weekly" -> "еженедельно"; e.recurrence.startsWith("Custom:") -> "по выбранным дням"; else -> "без повтора" }}","Streak: $streak days · ${e.recurrence}"), color = Violet, fontSize = 10.sp)
                Text(tr("Выполнено: ${dates.size} дней","Completed: ${dates.size} days"), color = TextMuted, fontSize = 10.sp)
            }
        }
    }
}


@Composable
private fun CalendarAndAnalytics(tr: (String,String)->String, entries: List<Entry>, history: Map<Long,List<String>>) {
    var month by remember { mutableStateOf(java.time.LocalDate.now().withDayOfMonth(1)) }
    var selected by remember { mutableStateOf(java.time.LocalDate.now()) }
    val allDates = history.values.flatten().toSet()
    val dueDates = entries.mapNotNull { it.dueDate.takeIf { value -> value.isNotBlank() } }.toSet()
    val monthPrefix = month.toString().take(7)
    val monthCompletions = history.values.sumOf { dates -> dates.count { it.startsWith(monthPrefix) } }
    val weekStart = java.time.LocalDate.now().minusDays(6)
    val weeklyCompletions = history.values.sumOf { dates -> dates.count { raw -> runCatching { val d = java.time.LocalDate.parse(raw); !d.isBefore(weekStart) && !d.isAfter(java.time.LocalDate.now()) }.getOrDefault(false) } }
    val monthDue = entries.count { it.dueDate.startsWith(monthPrefix) }
    val lastSevenDays = (6 downTo 0).map { offset -> java.time.LocalDate.now().minusDays(offset.toLong()) }
    val dailyCounts: List<Int> = lastSevenDays.map { date ->
        history.values.fold(0) { total: Int, dates: List<String> -> total + if (date.toString() in dates) 1 else 0 }
    }
    val maxDaily: Int = (dailyCounts.maxOrNull() ?: 0).coerceAtLeast(1)
    val selectedCompletions = entries.filter { selected.toString() in history[it.id].orEmpty() }
    val selectedDue = entries.filter { it.dueDate == selected.toString() }
    val monthNamesRu = listOf("Январь","Февраль","Март","Апрель","Май","Июнь","Июль","Август","Сентябрь","Октябрь","Ноябрь","Декабрь")
    val monthName = if (tr("RU","EN") == "RU") monthNamesRu[month.monthValue - 1] else month.month.name.lowercase().replaceFirstChar { it.uppercase() }
    CardBox {
        Text(tr("ОБЗОР АКТИВНОСТИ","ACTIVITY OVERVIEW"), color = Gold, fontSize = 10.sp, letterSpacing = 2.sp)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column { Text(weeklyCompletions.toString(), color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text(tr("За 7 дней","Last 7 days"), color = TextMuted, fontSize = 10.sp) }
            Column { Text(monthCompletions.toString(), color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text(tr("В этом месяце","This month"), color = TextMuted, fontSize = 10.sp) }
            Column { Text(monthDue.toString(), color = TextMain, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text(tr("Дедлайны","Due dates"), color = TextMuted, fontSize = 10.sp) }
        }
        Divider(color = Raised)
        Text(tr("АКТИВНОСТЬ ЗА 7 ДНЕЙ","LAST 7 DAYS"), color = Gold, fontSize = 10.sp, letterSpacing = 1.sp)
        Row(Modifier.fillMaxWidth().height(82.dp), horizontalArrangement = Arrangement.spacedBy(7.dp), verticalAlignment = Alignment.Bottom) {
            lastSevenDays.forEachIndexed { index, date ->
                Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                    Text(dailyCounts[index].toString(), color = TextMuted, fontSize = 9.sp)
                    Box(Modifier.fillMaxWidth().height((8f + 48f * dailyCounts[index].toFloat() / maxDaily.toFloat()).dp).background(if (date == java.time.LocalDate.now()) Gold else Violet.copy(alpha = 0.65f), RoundedCornerShape(topStart = 5.dp, topEnd = 5.dp)))
                    Text(date.dayOfMonth.toString(), color = TextMuted, fontSize = 9.sp)
                }
            }
        }
        Divider(color = Raised)
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { month = month.minusMonths(1); selected = month }) { Icon(Icons.Rounded.ChevronLeft, tr("Предыдущий месяц","Previous month"), tint = Gold) }
            Text("$monthName ${month.year}", color = TextMain, fontWeight = FontWeight.SemiBold)
            IconButton(onClick = { month = month.plusMonths(1); selected = month }) { Icon(Icons.Rounded.ChevronRight, tr("Следующий месяц","Next month"), tint = Gold) }
        }
        Row(Modifier.fillMaxWidth()) {
            listOf("Пн" to "Mo", "Вт" to "Tu", "Ср" to "We", "Чт" to "Th", "Пт" to "Fr", "Сб" to "Sa", "Вс" to "Su").forEach { (ru, en) ->
                Box(Modifier.weight(1f), contentAlignment = Alignment.Center) { Text(tr(ru,en), color = TextMuted, fontSize = 9.sp) }
            }
        }
        val offset = month.dayOfWeek.value - 1
        val cells = List(offset) { 0 } + (1..month.lengthOfMonth()).toList()
        cells.chunked(7).forEach { week ->
            Row(Modifier.fillMaxWidth()) {
                week.forEach { number ->
                    if (number == 0) Spacer(Modifier.weight(1f).aspectRatio(1f))
                    else {
                        val date = month.withDayOfMonth(number)
                        val key = date.toString()
                        val marked = key in allDates || key in dueDates
                        Box(Modifier.weight(1f).padding(2.dp).aspectRatio(1f).background(if (selected == date) Color(0xFF66527F) else if (marked) Color(0xFF514365) else Raised.copy(alpha = 0.35f), CircleShape).clickable { selected = date }, contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                                Text(number.toString(), color = if (selected == date || marked) Gold else TextMuted, fontSize = 10.sp, fontWeight = if (marked) FontWeight.Bold else FontWeight.Normal)
                                if (marked) Box(Modifier.size(3.dp).background(Gold, CircleShape))
                            }
                        }
                    }
                }
                repeat(7-week.size) { Spacer(Modifier.weight(1f)) }
            }
        }
        Text(tr("Выбранная дата:","Selected date:") + " $selected", color = Violet, fontSize = 11.sp)
        val agenda = (selectedDue + selectedCompletions).distinctBy { it.id }
        if (agenda.isEmpty()) Text(tr("На эту дату нет запланированных или отмеченных действий.","No scheduled or completed activities on this date."), color = TextMuted, fontSize = 10.sp)
        else agenda.forEach { entry ->
            val due = entry.dueDate == selected.toString()
            val completed = selected.toString() in history[entry.id].orEmpty()
            Row(Modifier.fillMaxWidth().background(Raised.copy(alpha = 0.45f), RoundedCornerShape(10.dp)).padding(9.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(if (entry.kind == "habit") Icons.Rounded.Repeat else Icons.Rounded.CheckCircle, null, tint = if (completed) Gold else Violet, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(8.dp))
                Column(Modifier.weight(1f)) {
                    Text(entry.title, color = TextMain, fontSize = 11.sp)
                    Text(entry.category, color = TextMuted, fontSize = 9.sp)
                }
                Text(if (completed) tr("Выполнено","Done") else if (due) tr("Срок","Due") else "", color = if (completed) Gold else TextMuted, fontSize = 9.sp)
            }
        }
    }
}

@Composable private fun World(tr: (String,String)->String, quests: List<Entry>, onAdd: ()->Unit, onComplete: (Entry)->Unit, onRemove: (Entry)->Unit, steps: Int, worldMeters: Long) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item { Title(tr("АТЛАС МИРОВ","WORLD ATLAS"), tr("Путь начинается здесь","Your journey begins here")) }
        item { CardBox {
            Icon(Icons.Rounded.Explore, null, tint = Gold, modifier = Modifier.size(34.dp))
            Text("THE SHATTERED ATLAS", color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(tr("Осколки древнего атласа ждут исследователя. Выполняй квесты, чтобы продвигаться по своему пути.","Fragments of an ancient atlas await. Complete quests to advance your journey."), color = TextMuted, fontSize = 12.sp)
        } }
        item { CardBox {
            Text(tr("ПУТЬ ПО КАРТЕ","MAP PROGRESS"), color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text("%.2f km".format(worldMeters / 1000.0), color = TextMain, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text(tr("Шаги сегодня: %,d","Steps today: %,d").format(steps), color = TextMuted, fontSize = 12.sp)
            Text(tr("Каждый шаг превращается в пройденное расстояние.","Every step becomes distance travelled."), color = TextMuted, fontSize = 11.sp)
            Text(tr("Расстояние рассчитано по введённым шагам.","Distance is based on your manually entered steps."), color = TextMuted, fontSize = 10.sp)
        } }
        item { Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) { Text(tr("ТВОИ ЭКСПЕДИЦИИ","YOUR EXPEDITIONS"), color = TextMain, fontWeight = FontWeight.Bold); TextButton(onClick = onAdd) { Text("+ " + tr("Квест","Quest"), color = Gold) } } }
        if (quests.isEmpty()) item { Empty(tr("Пока нет экспедиций. Создай свой первый квест.","No expeditions yet. Create your first quest.")) }
        items(quests, key = { it.id }) { e -> EntryRow(e, tr, { onComplete(e) }, { onRemove(e) }) }
        item { Text(tr("Другие кампании: Город, забывший время • Завет Дикого корня • Академия пепла • Море звёзд","Other campaigns: The City That Forgot Time • Wildroot Covenant • Academy of Ashes • Sea of Stars"), color = TextMuted, fontSize = 11.sp) }
    }
}

@Composable private fun Character(tr: (String,String)->String, hero: String, onHero: (String)->Unit, level: Int, xp: Int, mana: Int) {
    var name by remember(hero) { mutableStateOf(hero) }
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item { Title(tr("ПЕРСОНАЖ","CHARACTER"), tr("Твой путь силы","Your path of power")) }
        item { CardBox {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(104.dp).background(Raised, CircleShape), contentAlignment = Alignment.Center) { Icon(Icons.Rounded.Person, null, tint = Gold, modifier = Modifier.size(62.dp)) }
                Text(hero, color = TextMain, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text(tr("Странник арканы","Arcane Wanderer"), color = Violet)
                Text(tr("Уровень","Level") + " $level  •  $xp XP", color = Gold, fontSize = 12.sp)
            } }
        } }
        item { CardBox {
            Text(tr("ИМЯ ПЕРСОНАЖА","CHARACTER NAME"), color = Gold, fontSize = 10.sp)
            OutlinedTextField(value = name, onValueChange = { name = it }, modifier = Modifier.fillMaxWidth(), singleLine = true)
            Button(onClick = { if (name.isNotBlank()) onHero(name.trim()) }, colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)) { Text(tr("Сохранить","Save")) }
        } }
        item { Text(tr("ШКОЛЫ РАЗВИТИЯ","DISCIPLINES"), color = TextMain, fontWeight = FontWeight.Bold) }
        item { listOf("Arcana" to tr("Магия и заклинания","Magic & spells"), "Alchemy" to tr("Алхимия и рецепты","Alchemy & recipes"), "Exploration" to tr("Исследование мира","World exploration"), "Wisdom" to tr("Знания и рефлексия","Knowledge & reflection"), "Crafting" to tr("Создание предметов","Item crafting")).forEach { (n,d) -> Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) { Icon(Icons.Rounded.AutoAwesome, null, tint = Gold); Spacer(Modifier.width(12.dp)); Column { Text(n, color = TextMain, fontWeight = FontWeight.SemiBold); Text(d, color = TextMuted, fontSize = 11.sp) } } } }
    }
}

@Composable private fun Sanctum(tr: (String,String)->String, mana: Int, onRestore: ()->Unit, soundEffectsOn: Boolean, onSoundEffectsChange: (Boolean)->Unit, workshop: String, onExportBackup: ()->Unit, onImportBackup: ()->Unit) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        item { Title(tr("САНКТУМ","SANCTUM"), tr("Башня мага","The mage's tower")) }
        item { CardBox {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) { Icon(Icons.Rounded.Castle, null, tint = Gold, modifier = Modifier.size(76.dp)) }
            Text(tr("ТВОЯ БАШНЯ","YOUR TOWER"), color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Text(tr("Место для отдыха, исследований и создания собственной истории.","A place to rest, research and shape your own story."), color = TextMuted, fontSize = 12.sp)
            Text(tr("Мана","Mana") + "  $mana / 100", color = Violet)
            LinearProgressIndicator(progress = { mana / 100f }, modifier = Modifier.fillMaxWidth(), color = Violet, trackColor = Raised)
            OutlinedButton(onClick = onRestore) { Text(tr("Восстановить 10 маны","Restore 10 mana"), color = Gold) }
        } }
        item { CardBox {
            Text(tr("ЗВУКОВОЕ ОФОРМЛЕНИЕ","SOUND SETTINGS"), color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column(Modifier.weight(1f)) { Text(tr("Звуковые эффекты","Sound effects"), color = TextMain); Text(tr("Награды, отметки и взаимодействия","Rewards, check-ins and interactions"), color = TextMuted, fontSize = 11.sp) }
                Switch(checked = soundEffectsOn, onCheckedChange = onSoundEffectsChange)
            }
            Text(tr("Фоновая музыка появится в следующем этапе. Её можно будет отключать отдельно.","Ambient music will be added in a later stage, with its own separate control."), color = TextMuted, fontSize = 11.sp)
        } }
        item { CardBox {
            Text(tr("РЕЗЕРВНАЯ КОПИЯ","BACKUP & RESTORE"), color = Gold, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            Text(tr("Сохрани данные ARCANA в JSON или восстанови их из ранее созданной копии.","Save ARCANA data as JSON or restore it from an earlier backup."), color = TextMuted, fontSize = 11.sp)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onExportBackup, modifier = Modifier.weight(1f)) { Icon(Icons.Rounded.FileDownload, null); Spacer(Modifier.width(5.dp)); Text(tr("Экспорт","Export"), color = Gold) }
                OutlinedButton(onClick = onImportBackup, modifier = Modifier.weight(1f)) { Icon(Icons.Rounded.FileUpload, null); Spacer(Modifier.width(5.dp)); Text(tr("Импорт","Import"), color = Gold) }
            }
        } }
        item { Text(tr("КОМНАТЫ","ROOMS"), color = TextMain, fontWeight = FontWeight.Bold) }
        item { listOf(Icons.Rounded.MenuBook to tr("Библиотека","Library"), Icons.Rounded.Science to tr("Лаборатория","Laboratory"), Icons.Rounded.Visibility to tr("Обсерватория","Observatory"), Icons.Rounded.Inventory2 to tr("Сокровищница","Treasury"), Icons.Rounded.LocalFlorist to tr("Сад фамильяров","Familiar garden")).forEach { (ic, label) -> Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(14.dp)).padding(15.dp), verticalAlignment = Alignment.CenterVertically) { Icon(ic, null, tint = Gold); Spacer(Modifier.width(12.dp)); Text(label, color = TextMain); Spacer(Modifier.weight(1f)); Icon(Icons.Rounded.LockOpen, null, tint = TextMuted) }; Spacer(Modifier.height(7.dp)) } }
        item { Text(tr("Следующие системы расширения: крафт, алхимические рецепты, артефакты и питомцы.","Next systems: crafting, alchemy recipes, artifacts and familiars."), color = TextMuted, fontSize = 11.sp) }
    }
}

@Composable
private fun CardBox(content: @Composable ColumnScope.()->Unit) {
    val shape = RoundedCornerShape(20.dp)
    Column(
        Modifier.fillMaxWidth()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF2A233B), Panel, Color(0xFF191525))),
                shape
            )
            .border(1.dp, Color(0xFF514365), shape)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp),
        content = content
    )
}
@Composable private fun Stat(modifier: Modifier, value: String, label: String) { Column(modifier.background(Panel, RoundedCornerShape(15.dp)).padding(12.dp)) { Text(value, color = Gold, fontSize = 22.sp, fontWeight = FontWeight.Bold); Text(label, color = TextMuted, fontSize = 8.sp, letterSpacing = 1.sp) } }
@Composable
private fun Title(kicker: String, heading: String) {
    Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(Modifier.width(22.dp).height(1.dp).background(Gold))
            Text(kicker, color = Gold, fontSize = 10.sp, letterSpacing = 2.2.sp, fontWeight = FontWeight.SemiBold)
            Box(Modifier.width(22.dp).height(1.dp).background(Color(0xFF514365)))
        }
        Text(heading, color = TextMain, fontSize = 26.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.2.sp)
    }
}
@Composable private fun Empty(message: String) { Box(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(15.dp)).padding(20.dp), contentAlignment = Alignment.Center) { Text(message, color = TextMuted, fontSize = 12.sp) } }
@Composable
private fun EntryRow(e: Entry, tr: (String,String)->String, onClick: ()->Unit, onRemove: ()->Unit, onEdit: (() -> Unit)? = null) {
    var confirmDelete by remember(e.id) { mutableStateOf(false) }
    Row(
        Modifier.fillMaxWidth()
            .background(Panel, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(start = 14.dp, top = 8.dp, bottom = 8.dp, end = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            if (e.kind == "habit") Icons.Rounded.Repeat else if (e.kind == "quest") Icons.Rounded.Explore else Icons.Rounded.CheckCircle,
            null, tint = Gold
        )
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(e.title, color = if (e.done) TextMuted else TextMain)
            Text(e.category, color = TextMuted, fontSize = 9.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(if (e.done) "✓" else if (e.kind == "quest") "+20 XP" else "+10 XP", color = Gold, fontSize = 11.sp)
            if (e.dueDate.isNotBlank()) {
                val overdue = !e.done && runCatching { java.time.LocalDate.parse(e.dueDate).isBefore(java.time.LocalDate.now()) }.getOrDefault(false)
                Text(if (overdue) tr("Просрочено","Overdue") else e.dueDate, color = if (overdue) Color(0xFFE28B83) else TextMuted, fontSize = 9.sp)
            }
            Text(tr(when(e.priority){"High"->"Высокий";"Low"->"Низкий";else->"Обычный"},e.priority), color = if(e.priority=="High") Color(0xFFE28B83) else TextMuted, fontSize = 9.sp)
        }
        if (onEdit != null) IconButton(onClick = onEdit) { Icon(Icons.Rounded.Edit, tr("Изменить","Edit"), tint = Violet) }
        IconButton(onClick = { confirmDelete = true }) {
            Icon(Icons.Rounded.DeleteOutline, tr("Удалить","Delete"), tint = TextMuted)
        }
    }
    if (confirmDelete) {
        AlertDialog(
            onDismissRequest = { confirmDelete = false },
            title = { Text(tr("Удалить запись?","Delete entry?"), color = TextMain) },
            text = { Text(tr("«${e.title}» будет удалена из списка. Это действие нельзя отменить.","“${e.title}” will be removed from the list. This cannot be undone."), color = TextMuted) },
            confirmButton = {
                TextButton(onClick = { confirmDelete = false; onRemove() }) {
                    Text(tr("Удалить","Delete"), color = Color(0xFFE28B83))
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmDelete = false }) {
                    Text(tr("Отмена","Cancel"), color = Gold)
                }
            },
            containerColor = Panel,
            titleContentColor = TextMain,
            textContentColor = TextMuted
        )
    }
}
private fun readCompletionDates(p: android.content.SharedPreferences, id: Long): List<String> = try {
    val raw = p.getString("completionDates:$id", "[]") ?: "[]"
    val a = JSONArray(raw)
    val dates = (0 until a.length()).map { a.optString(it) }.filter { it.matches(Regex("\\d{4}-\\d{2}-\\d{2}")) }.toMutableSet()
    // One-time migration: preserve the currently stored habit completion as history.
    p.getString("habitDoneDate:$id", null)?.let { dates.add(it) }
    dates.sorted()
} catch (_: Exception) { emptyList() }

private fun recordCompletionDate(p: android.content.SharedPreferences, id: Long, date: String) {
    val dates = readCompletionDates(p, id).toMutableSet()
    if (dates.add(date)) {
        val a = JSONArray()
        dates.sorted().forEach { a.put(it) }
        p.edit().putString("completionDates:$id", a.toString()).apply()
    }
}

private fun currentStreak(dates: List<String>, recurrence: String = "Daily"): Int {
    val completed = dates.toHashSet()
    var day = java.time.LocalDate.now()
    if (recurrence == "Weekly") {
        val latest = dates.mapNotNull { runCatching { java.time.LocalDate.parse(it) }.getOrNull() }.maxOrNull() ?: return 0
        if (java.time.temporal.ChronoUnit.DAYS.between(latest, day) > 7) return 0
        var cursor = latest
        var streak = 0
        while (cursor.toString() in completed) {
            streak++
            cursor = cursor.minusWeeks(1)
        }
        return streak
    }
    if (day.toString() !in completed) day = day.minusDays(1)
    var streak = 0
    while (true) {
        val scheduled = when {
            recurrence == "Weekdays" -> day.dayOfWeek.value <= 5
            recurrence.startsWith("Custom:") -> recurrence.removePrefix("Custom:").split(",").mapNotNull { it.toIntOrNull() }.contains(day.dayOfWeek.value)
            else -> true
        }
        if (!scheduled) {
            day = day.minusDays(1)
            continue
        }
        if (day.toString() !in completed) break
        streak++
        day = day.minusDays(1)
    }
    return streak
}

private fun backupPreferences(p: android.content.SharedPreferences): String {
    val root = JSONObject()
    val values = p.all
    values.forEach { (key, value) ->
        val item = JSONObject()
        when (value) {
            is String -> item.put("type", "string").put("value", value)
            is Int -> item.put("type", "int").put("value", value)
            is Long -> item.put("type", "long").put("value", value)
            is Boolean -> item.put("type", "boolean").put("value", value)
            is Float -> item.put("type", "float").put("value", value.toDouble())
            is Set<*> -> { val array = JSONArray(); value.filterIsInstance<String>().forEach { array.put(it) }; item.put("type", "set").put("value", array) }
        }
        root.put(key, item)
    }
    return JSONObject().put("format", "arcana-backup").put("version", 1).put("preferences", root).toString(2)
}
private fun restorePreferences(p: android.content.SharedPreferences, raw: String) {
    val root = JSONObject(raw)
    require(root.optString("format") == "arcana-backup") { "Not an ARCANA backup" }
    val values = root.getJSONObject("preferences")
    val editor = p.edit().clear()
    val keys = values.keys()
    while (keys.hasNext()) {
        val key = keys.next()
        val item = values.getJSONObject(key)
        when (item.optString("type")) {
            "string" -> editor.putString(key, item.optString("value"))
            "int" -> editor.putInt(key, item.optInt("value"))
            "long" -> editor.putLong(key, item.optLong("value"))
            "boolean" -> editor.putBoolean(key, item.optBoolean("value"))
            "float" -> editor.putFloat(key, item.optDouble("value").toFloat())
            "set" -> { val a = item.optJSONArray("value") ?: JSONArray(); editor.putStringSet(key, (0 until a.length()).map { a.optString(it) }.toSet()) }
        }
    }
    editor.apply()
}
private fun readGoals(p: android.content.SharedPreferences): List<Goal> = try { val a = JSONArray(p.getString("goals", "[]")); (0 until a.length()).map { val o = a.getJSONObject(it); Goal(o.getLong("id"), o.getString("title"), o.optInt("target", 1).coerceAtLeast(1), o.optInt("current", 0).coerceAtLeast(0), o.optString("unit", "times"), o.optBoolean("rewardClaimed", false)) } } catch (_: Exception) { emptyList() }
private fun writeGoals(goals: List<Goal>): String { val a = JSONArray(); goals.forEach { a.put(JSONObject().put("id",it.id).put("title",it.title).put("target",it.target).put("current",it.current).put("unit",it.unit).put("rewardClaimed",it.rewardClaimed)) }; return a.toString() }
private fun readEntries(p: android.content.SharedPreferences): List<Entry> = try { val a = JSONArray(p.getString("entries", "[]")); (0 until a.length()).map { val o = a.getJSONObject(it); Entry(o.getLong("id"), o.getString("title"), o.optBoolean("done"), o.optString("kind","task"), o.optString("category","Personal"), o.optString("priority","Normal"), o.optString("dueDate",""), o.optString("recurrence","None")) } } catch (_: Exception) { emptyList() }
private fun writeEntries(entries: List<Entry>): String { val a = JSONArray(); entries.forEach { a.put(JSONObject().put("id",it.id).put("title",it.title).put("done",it.done).put("kind",it.kind).put("category",it.category).put("priority",it.priority).put("dueDate",it.dueDate).put("recurrence",it.recurrence)) }; return a.toString() }
