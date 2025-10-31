package androidx.work.impl.background.systemalarm;

import a0.f;
import a7.g;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.d;
import g5.l;
import g5.m;
import h5.w;
import h5.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p5.i;
import p5.j;
import p5.s;
import p5.v;

/* compiled from: CommandHandler.java */
/* loaded from: classes.dex */
public final class a implements h5.d {

    /* renamed from: f, reason: collision with root package name */
    public static final String f6017f = l.f("CommandHandler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f6018a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6019b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Object f6020c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final g5.b f6021d;

    /* renamed from: e, reason: collision with root package name */
    public final x f6022e;

    public a(@NonNull Context context, g gVar, @NonNull x xVar) {
        this.f6018a = context;
        this.f6021d = gVar;
        this.f6022e = xVar;
    }

    public static p5.l b(@NonNull Intent intent) {
        return new p5.l(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void c(@NonNull Intent intent, @NonNull p5.l lVar) {
        intent.putExtra("KEY_WORKSPEC_ID", lVar.f27060a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", lVar.f27061b);
    }

    public final void a(int i10, @NonNull Intent intent, @NonNull d dVar) {
        boolean z10;
        List<w> list;
        boolean z11;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            l.d().a(f6017f, "Handling constraints changed " + intent);
            b bVar = new b(this.f6018a, this.f6021d, i10, dVar);
            ArrayList<s> l10 = dVar.f6047e.f15494c.u().l();
            String str = ConstraintProxy.f6008a;
            Iterator it = l10.iterator();
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            while (it.hasNext()) {
                g5.d dVar2 = ((s) it.next()).f27077j;
                z12 |= dVar2.f14600d;
                z13 |= dVar2.f14598b;
                z14 |= dVar2.f14601e;
                if (dVar2.f14597a != m.NOT_REQUIRED) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z15 |= z11;
                if (z12 && z13 && z14 && z15) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f6009a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = bVar.f6024a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z12).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z13).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z14).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z15);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(l10.size());
            long d5 = bVar.f6025b.d();
            for (s sVar : l10) {
                if (d5 >= sVar.a() && (!sVar.b() || bVar.f6027d.a(sVar))) {
                    arrayList.add(sVar);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                s sVar2 = (s) it2.next();
                String str3 = sVar2.f27069a;
                p5.l a10 = v.a(sVar2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                c(intent3, a10);
                l.d().a(b.f6023e, f.i("Creating a delay_met command for workSpec with id (", str3, ")"));
                dVar.f6044b.b().execute(new d.b(bVar.f6026c, intent3, dVar));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            l.d().a(f6017f, "Handling reschedule " + intent + ", " + i10);
            dVar.f6047e.f();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras != null && !extras.isEmpty() && extras.get(strArr[0]) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            l.d().b(f6017f, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            p5.l b9 = b(intent);
            String str4 = f6017f;
            l.d().a(str4, "Handling schedule work for " + b9);
            WorkDatabase workDatabase = dVar.f6047e.f15494c;
            workDatabase.c();
            try {
                s t7 = workDatabase.u().t(b9.f27060a);
                if (t7 == null) {
                    l.d().g(str4, "Skipping scheduling " + b9 + " because it's no longer in the DB");
                } else if (t7.f27070b.isFinished()) {
                    l.d().g(str4, "Skipping scheduling " + b9 + "because it is finished.");
                } else {
                    long a11 = t7.a();
                    boolean b10 = t7.b();
                    Context context2 = this.f6018a;
                    if (!b10) {
                        l.d().a(str4, "Setting up Alarms for " + b9 + "at " + a11);
                        j5.a.b(context2, workDatabase, b9, a11);
                    } else {
                        l.d().a(str4, "Opportunistically setting an alarm for " + b9 + "at " + a11);
                        j5.a.b(context2, workDatabase, b9, a11);
                        Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                        intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                        dVar.f6044b.b().execute(new d.b(i10, intent4, dVar));
                    }
                    workDatabase.n();
                }
                return;
            } finally {
                workDatabase.j();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f6020c) {
                p5.l b11 = b(intent);
                l d10 = l.d();
                String str5 = f6017f;
                d10.a(str5, "Handing delay met for " + b11);
                if (!this.f6019b.containsKey(b11)) {
                    c cVar = new c(this.f6018a, i10, dVar, this.f6022e.d(b11));
                    this.f6019b.put(b11, cVar);
                    cVar.f();
                } else {
                    l.d().a(str5, "WorkSpec " + b11 + " is is already being handled for ACTION_DELAY_MET");
                }
            }
            return;
        }
        if ("ACTION_STOP_WORK".equals(action)) {
            Bundle extras2 = intent.getExtras();
            String string = extras2.getString("KEY_WORKSPEC_ID");
            boolean containsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
            x xVar = this.f6022e;
            if (containsKey) {
                int i11 = extras2.getInt("KEY_WORKSPEC_GENERATION");
                ArrayList arrayList2 = new ArrayList(1);
                w b12 = xVar.b(new p5.l(string, i11));
                list = arrayList2;
                if (b12 != null) {
                    arrayList2.add(b12);
                    list = arrayList2;
                }
            } else {
                list = xVar.c(string);
            }
            for (w wVar : list) {
                l.d().a(f6017f, a0.a.k("Handing stopWork work for ", string));
                dVar.f6052r.b(wVar);
                WorkDatabase workDatabase2 = dVar.f6047e.f15494c;
                p5.l lVar = wVar.f15558a;
                String str6 = j5.a.f17793a;
                j r10 = workDatabase2.r();
                i h = r10.h(lVar);
                if (h != null) {
                    j5.a.a(this.f6018a, lVar, h.f27055c);
                    l.d().a(j5.a.f17793a, "Removing SystemIdInfo for workSpecId (" + lVar + ")");
                    r10.a(lVar);
                }
                dVar.e(wVar.f15558a, false);
            }
            return;
        }
        if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
            p5.l b13 = b(intent);
            boolean z16 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            l.d().a(f6017f, "Handling onExecutionCompleted " + intent + ", " + i10);
            e(b13, z16);
            return;
        }
        l.d().g(f6017f, "Ignoring intent " + intent);
    }

    @Override // h5.d
    public final void e(@NonNull p5.l lVar, boolean z10) {
        synchronized (this.f6020c) {
            c cVar = (c) this.f6019b.remove(lVar);
            this.f6022e.b(lVar);
            if (cVar != null) {
                cVar.g(z10);
            }
        }
    }
}
