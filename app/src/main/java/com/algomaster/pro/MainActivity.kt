package com.algomaster.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val emerald = Color(0xFF00C896)
private val crimson = Color(0xFFE5485B)
private val charcoal = Color(0xFF121619)
private val panel = Color(0xFF20272B)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { TradingApp() } }
}

@Composable
fun TradingApp() {
    var dark by remember { mutableStateOf(true) }
    var live by remember { mutableStateOf(false) }
    var askLive by remember { mutableStateOf(false) }
    var algo by remember { mutableStateOf(false) }
    var page by remember { mutableStateOf("Home") }
    var message by remember { mutableStateOf("") }
    val bg = if (dark) charcoal else Color(0xFFF4F6F7)
    val surface = if (dark) panel else Color.White
    val fg = if (dark) Color.White else Color(0xFF172026)
    val muted = if (dark) Color(0xFFB6C0C3) else Color(0xFF53636B)
    MaterialTheme(colorScheme = if (dark) darkColorScheme(primary=emerald, surface=surface, background=bg, onSurface=fg, onBackground=fg) else lightColorScheme(primary=Color(0xFF008B68), surface=surface, background=bg, onSurface=fg, onBackground=fg)) {
        Column(Modifier.fillMaxSize().background(bg)) {
            Column(Modifier.fillMaxWidth().background(surface).padding(14.dp)) {
                Row(verticalAlignment=Alignment.CenterVertically) {
                    Text("↗ AlgoMaster Pro", color=emerald, fontSize=21.sp, fontWeight=FontWeight.Bold, modifier=Modifier.weight(1f))
                    TextButton(onClick={ dark=!dark }) { Text(if(dark) "☀ Light" else "☾ Dark") }
                }
                Row(verticalAlignment=Alignment.CenterVertically, horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                    Text("PAPER", color=if(!live) muted else fg, fontWeight=FontWeight.Bold)
                    Switch(checked=live, onCheckedChange={ if(it) askLive=true else {live=false;algo=false} }, colors=SwitchDefaults.colors(checkedTrackColor=emerald, uncheckedTrackColor=Color.Gray))
                    Text("LIVE", color=if(live) emerald else muted, fontWeight=FontWeight.Bold)
                    Spacer(Modifier.weight(1f))
                    Text("Broker: OFFLINE", color=crimson, fontSize=11.sp)
                }
                Row(verticalAlignment=Alignment.CenterVertically) {
                    Text("Algo Master", fontWeight=FontWeight.SemiBold, modifier=Modifier.weight(1f))
                    Switch(checked=algo, onCheckedChange={ if(it) message="Automation unavailable: connect and verify a backend first." else algo=false }, enabled=algo)
                    Text(if(algo) "ON" else "OFF", color=muted)
                }
            }
            val pages=listOf("Home","Dashboard","Algo","Strategies","Backtest","Replay","Broker","Risk")
            Row(Modifier.horizontalScroll(rememberScrollState()).padding(8.dp), horizontalArrangement=Arrangement.spacedBy(6.dp)) {
                pages.forEach { p -> FilterChip(selected=page==p,onClick={page=p},label={Text(p)}) }
            }
            LazyColumn(Modifier.weight(1f).fillMaxWidth(), contentPadding=PaddingValues(12.dp), verticalArrangement=Arrangement.spacedBy(12.dp)) {
                item { Text(page, fontSize=24.sp, fontWeight=FontWeight.Bold, color=fg) }
                when(page) {
                    "Home", "Dashboard" -> {
                        item { CardBlock(surface) { Text("ACCOUNT OVERVIEW",color=muted); Text("₹0.00",fontSize=32.sp,fontWeight=FontWeight.Bold); Text("No broker or market feed connected",color=muted); Text(if(live) "LIVE SELECTED • ORDERS DISABLED" else "PAPER MODE • NO REAL ORDERS",color=if(live) crimson else muted) } }
                        item { CardBlock(surface) { Text("MARKETS",fontWeight=FontWeight.Bold); Text("NSE  •  BSE  •  NFO  •  MCX",color=muted); Text("Awaiting verified instrument sync and quotes",color=muted) } }
                        item { CardBlock(surface) { Text("QUICK SYSTEM",fontWeight=FontWeight.Bold); Text("Active strategies: 0",color=muted); Text("Open orders: 0",color=muted); Text("Today's P&L: ₹0.00",color=muted); Text("Kill switch: ACTIVE",color=crimson) } }
                        item { Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { Button(onClick={message="Buy disabled until trading engine is connected."},modifier=Modifier.weight(1f),colors=ButtonDefaults.buttonColors(containerColor=emerald)) {Text("BUY")}; Button(onClick={message="Sell disabled until trading engine is connected."},modifier=Modifier.weight(1f),colors=ButtonDefaults.buttonColors(containerColor=crimson)) {Text("SELL")} } }
                    }
                    "Algo", "Strategies" -> {
                        item { CardBlock(surface) { Text("STRATEGY CONTROL",fontWeight=FontWeight.Bold); Text("0 active • 0 configured",color=muted); Text("Automation requires a continuously running, authenticated backend.",color=muted); Button(onClick={message="Strategy editor is planned; execution is disabled."}) { Text("Create strategy") } } }
                        items(listOf("EMA crossover","RSI mean reversion","Breakout strategy")) { name -> CardBlock(surface) { Text(name,fontWeight=FontWeight.Bold); Text("Template only • Not enabled",color=muted) } }
                    }
                    "Backtest" -> item { CardBlock(surface) { Text("BACKTEST LAB",fontWeight=FontWeight.Bold); Text("Historical data not imported",color=muted); Text("Planned: commissions, slippage, drawdown, walk-forward testing and trade reports.",color=muted); Button(onClick={message="Backtest unavailable until historical data and engine are configured."}) {Text("Run backtest")} } }
                    "Replay" -> item { CardBlock(surface) { Text("BAR REPLAY",fontWeight=FontWeight.Bold); Text("No historical candles loaded",color=muted); Text("Planned: play, pause, step, speed and simulated fills.",color=muted); Button(onClick={message="Replay unavailable until candles are imported."}) {Text("▶ Play") } } }
                    "Broker" -> item { CardBlock(surface) { Text("ALICE BLUE",fontWeight=FontWeight.Bold); Text("Disconnected",color=crimson); Text("App code, API secret and redirect URL must be configured securely on a server.",color=muted); Text("Never paste your API secret into an untrusted app.",color=muted); Button(onClick={message="Broker login not configured. No credentials are stored on this device."}) {Text("Connect broker")}; Text("Segments: NSE • BSE • NFO • MCX",color=muted); Text("Sync: Not started",color=muted) } }
                    "Risk" -> item { CardBlock(surface) { Text("RISK MANAGER",fontWeight=FontWeight.Bold); Text("GLOBAL KILL SWITCH: ON",color=crimson); Text("All live orders and automation are disabled in this starter build.",color=muted); Text("Planned: daily loss limit, max order size, max exposure, trailing stop, order reconciliation and audit logs.",color=muted) } }
                }
                item { Text("Prototype • No live orders • No simulated market data",color=muted,fontSize=11.sp,textAlign=TextAlign.Center,modifier=Modifier.fillMaxWidth()) }
            }
            if(message.isNotEmpty()) { Text(message,Modifier.fillMaxWidth().background(surface).padding(12.dp),color=crimson,fontSize=12.sp); TextButton(onClick={message=""}) {Text("Dismiss")} }
        }
        if(askLive) AlertDialog(onDismissRequest={askLive=false},title={Text("Switch to LIVE mode?")},text={Text("Live mode can involve real money. This starter app has no authenticated broker connection, so live orders and automation remain disabled.")},confirmButton={TextButton(onClick={live=true;askLive=false;algo=false}) {Text("Confirm mode")}},dismissButton={TextButton(onClick={askLive=false}) {Text("Stay on Paper")}})
    }
}

@Composable private fun CardBlock(color: Color, content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().background(color,RoundedCornerShape(16.dp)).padding(18.dp),verticalArrangement=Arrangement.spacedBy(9.dp),content=content)
}
