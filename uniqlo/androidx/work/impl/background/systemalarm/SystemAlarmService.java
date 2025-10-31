package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.background.systemalarm.d;
import g5.l;
import h5.r;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import q5.u;
import q5.v;

/* loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService implements d.c {

    /* renamed from: d, reason: collision with root package name */
    public static final String f6014d = l.f("SystemAlarmService");

    /* renamed from: b, reason: collision with root package name */
    public d f6015b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6016c;

    public final void a() {
        boolean z10;
        this.f6016c = true;
        l.d().a(f6014d, "All commands completed in dispatcher");
        String str = u.f28139a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (v.f28140a) {
            linkedHashMap.putAll(v.f28141b);
            Unit unit = Unit.f21786a;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                l.d().g(u.f28139a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        d dVar = new d(this);
        this.f6015b = dVar;
        if (dVar.f6051q != null) {
            l.d().b(d.f6042s, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            dVar.f6051q = this;
        }
        this.f6016c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f6016c = true;
        d dVar = this.f6015b;
        dVar.getClass();
        l.d().a(d.f6042s, "Destroying SystemAlarmDispatcher");
        r rVar = dVar.f6046d;
        synchronized (rVar.f15527k) {
            rVar.f15526j.remove(dVar);
        }
        dVar.f6051q = null;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f6016c) {
            l.d().e(f6014d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            d dVar = this.f6015b;
            dVar.getClass();
            l d5 = l.d();
            String str = d.f6042s;
            d5.a(str, "Destroying SystemAlarmDispatcher");
            r rVar = dVar.f6046d;
            synchronized (rVar.f15527k) {
                rVar.f15526j.remove(dVar);
            }
            dVar.f6051q = null;
            d dVar2 = new d(this);
            this.f6015b = dVar2;
            if (dVar2.f6051q != null) {
                l.d().b(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                dVar2.f6051q = this;
            }
            this.f6016c = false;
        }
        if (intent != null) {
            this.f6015b.a(intent, i11);
            return 3;
        }
        return 3;
    }
}
