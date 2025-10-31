package h0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* compiled from: NotificationManagerCompat.java */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final NotificationManager f15040a;

    static {
        new HashSet();
    }

    public r(Context context) {
        this.f15040a = (NotificationManager) context.getSystemService("notification");
    }

    public final boolean a() {
        return this.f15040a.areNotificationsEnabled();
    }
}
