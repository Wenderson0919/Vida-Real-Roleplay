package com.xyron.game.launcher;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.xyron.game.R;

public class VrrpMessagingService extends FirebaseMessagingService {
    private static final String CHANNEL_ID = "vrrp_avisos_channel";

    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        String title = "VIDA REAL ROLEPLAY";
        String body = "";
        if (remoteMessage.getNotification() != null) {
            if (remoteMessage.getNotification().getTitle() != null) title = remoteMessage.getNotification().getTitle();
            if (remoteMessage.getNotification().getBody() != null) body = remoteMessage.getNotification().getBody();
        }
        if (remoteMessage.getData().containsKey("title")) title = remoteMessage.getData().get("title");
        if (remoteMessage.getData().containsKey("body")) body = remoteMessage.getData().get("body");
        if (body == null || body.isEmpty()) return;

        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(CHANNEL_ID, "Avisos Vida Real RP", NotificationManager.IMPORTANCE_HIGH);
            ch.enableLights(true);
            ch.setLightColor(0xFF00E676);
            nm.createNotificationChannel(ch);
        }
        Intent intent = new Intent(this, EntryActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        int flags = PendingIntent.FLAG_ONE_SHOT | (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M ? PendingIntent.FLAG_IMMUTABLE : 0);
        PendingIntent pi = PendingIntent.getActivity(this, 0, intent, flags);

        NotificationCompat.Builder nb = new NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.mipmap.vertice_launcher)
            .setContentTitle(title)
            .setContentText(body)
            .setStyle(new NotificationCompat.BigTextStyle().bigText(body))
            .setColor(0xFF00E676)
            .setAutoCancel(true)
            .setContentIntent(pi);
        nm.notify((int) (System.currentTimeMillis() & 0x7FFFFFFF), nb.build());
    }
}
