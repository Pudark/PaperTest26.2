package io.github.Pudark.knockTest;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.Vector;

public final class KnockTest extends JavaPlugin implements Listener {

    // ========== 区域范围（按方块坐标，包含边界） ==========
    private static final int MIN_X = 64;   // X 最小值
    private static final int MAX_X = 64;   // X 最大值
    private static final int MIN_Y = 63;    // Y 最小值（单层时设相同值）
    private static final int MAX_Y = 63;    // Y 最大值
    private static final int MIN_Z = 29;   // Z 最小值
    private static final int MAX_Z = 32;   // Z 最大值
    // =======================================================

    // ========== 速度向量 ==========
    private static final double VEL_X = 2.0;   // X方向（正=东）
    private static final double VEL_Y = 0.5;   // Y方向（正=上）
    private static final double VEL_Z = 0.0;   // Z方向（正=南）
    // ===============================

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("KnockTest 插件已启动！");
        getLogger().info("触发区域: X[" + MIN_X + "~" + MAX_X + "] Y[" + MIN_Y + "~" + MAX_Y + "] Z[" + MIN_Z + "~" + MAX_Z + "]");
    }

    @Override
    public void onDisable() {
        getLogger().info("KnockTest 插件已卸载。");
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();
        Location to = event.getTo();
        if (to == null) return;

        int blockX = to.getBlockX();
        int blockY = to.getBlockY();
        int blockZ = to.getBlockZ();

        // 检测玩家脚部方块是否在范围内（包含边界）
        if (blockX >= MIN_X && blockX <= MAX_X &&
                blockY >= MIN_Y && blockY <= MAX_Y &&
                blockZ >= MIN_Z && blockZ <= MAX_Z) {

            // 施加固定速度
            player.setVelocity(new Vector(VEL_X, VEL_Y, VEL_Z));

            // 控制台输出（可选）
            getLogger().info(player.getName() + " 在区域内被弹飞！位置: (" + blockX + ", " + blockY + ", " + blockZ + ")");
        }
    }
}