package h0;

import android.app.Notification;
import android.os.Bundle;
import androidx.annotation.NonNull;

/* compiled from: NotificationCompat.java */
/* loaded from: classes.dex */
public final class l extends o {

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f15013b;

    @Override // h0.o
    public final void a(@NonNull Bundle bundle) {
        super.a(bundle);
    }

    @Override // h0.o
    public final void b(p pVar) {
        new Notification.BigTextStyle(pVar.f15036b).setBigContentTitle(null).bigText(this.f15013b);
    }

    @Override // h0.o
    @NonNull
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigTextStyle";
    }
}
