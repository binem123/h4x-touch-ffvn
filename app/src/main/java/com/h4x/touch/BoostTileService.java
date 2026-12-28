package com.h4x.touch;

import android.content.Intent;
import android.graphics.drawable.Icon;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

/** Quick Settings tile: toggle H4X competitive mode from the notification shade. */
public class BoostTileService extends TileService {
    @Override
    public void onStartListening() {
        super.onStartListening();
        updateTile();
    }

    @Override
    public void onClick() {
        super.onClick();
        if (CompetitiveMode.isActive(this)) {
            CompetitiveMode.disable(this);
            updateTile();
            return;
        }
        if (CompetitiveMode.enable(this)) {
            updateTile();
            return;
        }
        try {
            Intent i = new Intent(this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivityAndCollapse(i);
        } catch (Exception ignored) {}
    }

    private void updateTile() {
        try {
            Tile tile = getQsTile();
            if (tile == null) return;
            boolean on = CompetitiveMode.isActive(this);
            tile.setState(on ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
            tile.setLabel(on ? "H4X Boost: Bật" : "H4X Boost");
            tile.setIcon(Icon.createWithResource(this, R.drawable.ic_stat_hud));
            tile.updateTile();
        } catch (Exception ignored) {}
    }
}
