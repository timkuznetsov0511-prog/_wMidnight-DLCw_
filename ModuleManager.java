package com.hexobro.midnight;

import java.util.ArrayList;
import java.util.List;

public final class ModuleManager {
    public static final List<String> CATEGORIES = List.of("Combat", "Movement", "Render", "Player", "HUD");
    public static final List<Module> MODULES = new ArrayList<>();

    static {
        add("Combat", "AimAssist", "AntiBot", "HitBoxes", "AutoClicker", "AutoTotem", "AutoArmor", "CPSCounter", "TargetHUD", "HitColor", "CrosshairPlus", "TotemPopCounter", "AttackIndicator", "DamageNumbers", "HitParticles", "ComboCounter", "ReachDisplay", "CooldownDisplay", "ArrowCounter", "PotionTracker", "CombatInfo");
        add("Movement", "Fly", "Jesus", "Speed", "NoSlow", "Sprint", "Step", "Spider", "HighJump", "LongJump", "AirJump", "ElytraHelper", "Parkour", "SafeWalk", "MotionHUD", "JumpCircle", "LandingEffect", "StrafeInfo", "VelocityDisplay", "FallDistance", "MoveDirection");
        add("Render", "ESP", "Tracers", "NameTags", "FullBright", "Glow", "ItemESP", "BlockESP", "ChestESP", "PlayerESP", "MobESP", "Chams", "EntityGlow", "StorageESP", "DroppedItems", "ProjectileESP", "WaypointBeam", "WorldTime", "WeatherView", "ChunkBorders", "BlockOverlay");
        add("Player", "FreeCam", "NoFall", "AutoRespawn", "InventoryMove", "AntiAFK", "FastBreak", "FastPlace", "AutoFish", "AutoEat", "NoInteract", "ArmorHUD", "DurabilityHUD", "CoordsHUD", "PotionHUD", "EffectTimer", "TotemCounter", "ItemCooldown", "StatusInfo", "PingDisplay", "SessionStats");
        add("HUD", "ArrayList", "Watermark", "FPSCounter", "PingCounter", "Keystrokes", "ArmorStatus", "Coordinates", "DirectionHUD", "Speedometer", "Clock", "BrandTag", "ModuleList", "TargetInfo", "PotionEffects", "InventoryHUD", "ScoreboardHUD", "Crosshair", "HotbarInfo", "Notifications", "ThemeEditor");
    }

    private static void add(String category, String... names) {
        for (String name : names) MODULES.add(new Module(category, name));
    }

    private ModuleManager() {}
}
