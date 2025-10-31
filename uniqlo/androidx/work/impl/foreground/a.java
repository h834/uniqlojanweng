package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import g5.f;
import g5.l;
import h5.l0;
import h5.r;
import h5.w;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import l5.b;
import l5.d;
import l5.e;
import o5.c;
import p5.s;
import p5.v;
import ws.o1;

/* compiled from: SystemForegroundDispatcher.java */
/* loaded from: classes.dex */
public final class a implements d, h5.d {

    /* renamed from: r, reason: collision with root package name */
    public static final String f6071r = l.f("SystemFgDispatcher");

    /* renamed from: a, reason: collision with root package name */
    public final l0 f6072a;

    /* renamed from: b, reason: collision with root package name */
    public final s5.b f6073b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6074c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public p5.l f6075d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f6076e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f6077f;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f6078i;

    /* renamed from: p, reason: collision with root package name */
    public final e f6079p;

    /* renamed from: q, reason: collision with root package name */
    public InterfaceC0060a f6080q;

    /* compiled from: SystemForegroundDispatcher.java */
    /* renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0060a {
    }

    public a(@NonNull Context context) {
        l0 c10 = l0.c(context);
        this.f6072a = c10;
        this.f6073b = c10.f15495d;
        this.f6075d = null;
        this.f6076e = new LinkedHashMap();
        this.f6078i = new HashMap();
        this.f6077f = new HashMap();
        this.f6079p = new e(c10.f15500j);
        c10.f15497f.a(this);
    }

    @NonNull
    public static Intent a(@NonNull Context context, @NonNull p5.l lVar, @NonNull f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.f14606a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.f14607b);
        intent.putExtra("KEY_NOTIFICATION", fVar.f14608c);
        intent.putExtra("KEY_WORKSPEC_ID", lVar.f27060a);
        intent.putExtra("KEY_GENERATION", lVar.f27061b);
        return intent;
    }

    @NonNull
    public static Intent c(@NonNull Context context, @NonNull p5.l lVar, @NonNull f fVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", lVar.f27060a);
        intent.putExtra("KEY_GENERATION", lVar.f27061b);
        intent.putExtra("KEY_NOTIFICATION_ID", fVar.f14606a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", fVar.f14607b);
        intent.putExtra("KEY_NOTIFICATION", fVar.f14608c);
        return intent;
    }

    @Override // l5.d
    public final void b(@NonNull s sVar, @NonNull l5.b bVar) {
        if (bVar instanceof b.C0287b) {
            String str = sVar.f27069a;
            l.d().a(f6071r, a0.a.k("Constraints unmet for WorkSpec ", str));
            p5.l a10 = v.a(sVar);
            l0 l0Var = this.f6072a;
            l0Var.getClass();
            w token = new w(a10);
            r processor = l0Var.f15497f;
            Intrinsics.checkNotNullParameter(processor, "processor");
            Intrinsics.checkNotNullParameter(token, "token");
            l0Var.f15495d.d(new q5.s(processor, token, true, -512));
        }
    }

    public final void d(@NonNull Intent intent) {
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        p5.l lVar = new p5.l(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        l d5 = l.d();
        StringBuilder sb2 = new StringBuilder("Notifying with (id:");
        sb2.append(intExtra);
        sb2.append(", workSpecId: ");
        sb2.append(stringExtra);
        sb2.append(", notificationType :");
        d5.a(f6071r, a0.f.k(sb2, intExtra2, ")"));
        if (notification != null && this.f6080q != null) {
            f fVar = new f(intExtra, intExtra2, notification);
            LinkedHashMap linkedHashMap = this.f6076e;
            linkedHashMap.put(lVar, fVar);
            if (this.f6075d == null) {
                this.f6075d = lVar;
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.f6080q;
                systemForegroundService.f6067b.post(new b(systemForegroundService, intExtra, notification, intExtra2));
                return;
            }
            SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f6080q;
            systemForegroundService2.f6067b.post(new c(systemForegroundService2, intExtra, notification));
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i10 |= ((f) ((Map.Entry) it.next()).getValue()).f14607b;
                }
                f fVar2 = (f) linkedHashMap.get(this.f6075d);
                if (fVar2 != null) {
                    SystemForegroundService systemForegroundService3 = (SystemForegroundService) this.f6080q;
                    systemForegroundService3.f6067b.post(new b(systemForegroundService3, fVar2.f14606a, fVar2.f14608c, i10));
                }
            }
        }
    }

    @Override // h5.d
    public final void e(@NonNull p5.l lVar, boolean z10) {
        o1 o1Var;
        Map.Entry entry;
        synchronized (this.f6074c) {
            if (((s) this.f6077f.remove(lVar)) != null) {
                o1Var = (o1) this.f6078i.remove(lVar);
            } else {
                o1Var = null;
            }
            if (o1Var != null) {
                o1Var.cancel((CancellationException) null);
            }
        }
        f fVar = (f) this.f6076e.remove(lVar);
        if (lVar.equals(this.f6075d)) {
            if (this.f6076e.size() > 0) {
                Iterator it = this.f6076e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f6075d = (p5.l) entry.getKey();
                if (this.f6080q != null) {
                    f fVar2 = (f) entry.getValue();
                    InterfaceC0060a interfaceC0060a = this.f6080q;
                    SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0060a;
                    systemForegroundService.f6067b.post(new b(systemForegroundService, fVar2.f14606a, fVar2.f14608c, fVar2.f14607b));
                    SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f6080q;
                    systemForegroundService2.f6067b.post(new o5.d(systemForegroundService2, fVar2.f14606a));
                }
            } else {
                this.f6075d = null;
            }
        }
        InterfaceC0060a interfaceC0060a2 = this.f6080q;
        if (fVar != null && interfaceC0060a2 != null) {
            l.d().a(f6071r, "Removing Notification (id: " + fVar.f14606a + ", workSpecId: " + lVar + ", notificationType: " + fVar.f14607b);
            SystemForegroundService systemForegroundService3 = (SystemForegroundService) interfaceC0060a2;
            systemForegroundService3.f6067b.post(new o5.d(systemForegroundService3, fVar.f14606a));
        }
    }

    public final void f() {
        this.f6080q = null;
        synchronized (this.f6074c) {
            Iterator it = this.f6078i.values().iterator();
            while (it.hasNext()) {
                ((o1) it.next()).cancel((CancellationException) null);
            }
        }
        r rVar = this.f6072a.f15497f;
        synchronized (rVar.f15527k) {
            rVar.f15526j.remove(this);
        }
    }
}
