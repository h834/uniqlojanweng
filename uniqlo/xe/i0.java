package xe;

import af.b;
import af.f0;
import af.l;
import af.m;
import af.w;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import ef.c;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SessionReportingCoordinator.java */
/* loaded from: classes2.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final x f35587a;

    /* renamed from: b, reason: collision with root package name */
    public final df.b f35588b;

    /* renamed from: c, reason: collision with root package name */
    public final ef.a f35589c;

    /* renamed from: d, reason: collision with root package name */
    public final ze.e f35590d;

    /* renamed from: e, reason: collision with root package name */
    public final ze.l f35591e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f35592f;

    /* renamed from: g, reason: collision with root package name */
    public final ye.f f35593g;

    public i0(x xVar, df.b bVar, ef.a aVar, ze.e eVar, ze.l lVar, f0 f0Var, ye.f fVar) {
        this.f35587a = xVar;
        this.f35588b = bVar;
        this.f35589c = aVar;
        this.f35590d = eVar;
        this.f35591e = lVar;
        this.f35592f = f0Var;
        this.f35593g = fVar;
    }

    public static af.l a(af.l lVar, ze.e eVar, ze.l lVar2) {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        l.a aVar = new l.a(lVar);
        String b9 = eVar.f38331b.b();
        if (b9 != null) {
            aVar.f743e = new af.v(b9);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        ze.d reference = lVar2.f38359d.f38363a.getReference();
        synchronized (reference) {
            unmodifiableMap = Collections.unmodifiableMap(new HashMap(reference.f38326a));
        }
        List<f0.c> d5 = d(unmodifiableMap);
        ze.d reference2 = lVar2.f38360e.f38363a.getReference();
        synchronized (reference2) {
            unmodifiableMap2 = Collections.unmodifiableMap(new HashMap(reference2.f38326a));
        }
        List<f0.c> d10 = d(unmodifiableMap2);
        if (!d5.isEmpty() || !d10.isEmpty()) {
            m.a h = lVar.f735c.h();
            h.f754b = d5;
            h.f755c = d10;
            aVar.f741c = h.a();
        }
        return aVar.a();
    }

    public static f0.e.d b(af.l lVar, ze.l lVar2) {
        List<ze.j> a10 = lVar2.f38361f.a();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < a10.size(); i10++) {
            ze.j jVar = a10.get(i10);
            w.a aVar = new w.a();
            String e10 = jVar.e();
            if (e10 != null) {
                String c10 = jVar.c();
                if (c10 != null) {
                    aVar.f818a = new af.x(c10, e10);
                    String a11 = jVar.a();
                    if (a11 != null) {
                        aVar.f819b = a11;
                        String b9 = jVar.b();
                        if (b9 != null) {
                            aVar.f820c = b9;
                            aVar.f821d = jVar.d();
                            aVar.f822e = (byte) (aVar.f822e | 1);
                            arrayList.add(aVar.a());
                        } else {
                            throw new NullPointerException("Null parameterValue");
                        }
                    } else {
                        throw new NullPointerException("Null parameterKey");
                    }
                } else {
                    throw new NullPointerException("Null rolloutId");
                }
            } else {
                throw new NullPointerException("Null variantId");
            }
        }
        if (arrayList.isEmpty()) {
            return lVar;
        }
        l.a aVar2 = new l.a(lVar);
        aVar2.f744f = new af.y(arrayList);
        return aVar2.a();
    }

    public static i0 c(Context context, f0 f0Var, df.d dVar, a aVar, ze.e eVar, ze.l lVar, gf.a aVar2, ff.f fVar, l2.o oVar, j jVar, ye.f fVar2) {
        x xVar = new x(context, f0Var, aVar, aVar2, fVar);
        df.b bVar = new df.b(dVar, fVar, jVar);
        bf.a aVar3 = ef.a.f12889b;
        ea.w.b(context);
        return new i0(xVar, bVar, new ef.a(new ef.c(ea.w.a().c(new ca.a(ef.a.f12890c, ef.a.f12891d)).a("FIREBASE_CRASHLYTICS_REPORT", new ba.c("json"), ef.a.f12892e), fVar.b(), oVar)), eVar, lVar, f0Var, fVar2);
    }

    @NonNull
    public static List<f0.c> d(@NonNull Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                String value = entry.getValue();
                if (value != null) {
                    arrayList.add(new af.e(key, value));
                } else {
                    throw new NullPointerException("Null value");
                }
            } else {
                throw new NullPointerException("Null key");
            }
        }
        Collections.sort(arrayList, new w2.b(5));
        return Collections.unmodifiableList(arrayList);
    }

    public final void e(@NonNull Throwable th2, @NonNull Thread thread, @NonNull final String str, @NonNull String str2, long j10, boolean z10) {
        gf.b bVar;
        Boolean bool;
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        gf.b bVar2;
        boolean z11;
        final boolean equals = str2.equals("crash");
        x xVar = this.f35587a;
        Context context = xVar.f35655a;
        int i10 = context.getResources().getConfiguration().orientation;
        Stack stack = new Stack();
        for (Throwable th3 = th2; th3 != null; th3 = th3.getCause()) {
            stack.push(th3);
        }
        gf.c cVar = null;
        while (true) {
            boolean isEmpty = stack.isEmpty();
            bVar = xVar.f35658d;
            if (isEmpty) {
                break;
            }
            Throwable th4 = (Throwable) stack.pop();
            cVar = new gf.c(th4.getLocalizedMessage(), th4.getClass().getName(), bVar.k(th4.getStackTrace()), cVar);
        }
        l.a aVar = new l.a();
        aVar.f740b = str2;
        aVar.f739a = j10;
        aVar.f745g = (byte) (aVar.f745g | 1);
        f0.e.d.a.c c10 = ue.f.f32503a.c(context);
        if (c10.a() > 0) {
            if (c10.a() != 100) {
                z11 = true;
            } else {
                z11 = false;
            }
            bool = Boolean.valueOf(z11);
        } else {
            bool = null;
        }
        ArrayList b9 = ue.f.b(context);
        byte b10 = (byte) (1 | 0);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = cVar.f14769c;
        String name = thread.getName();
        if (name != null) {
            byte b11 = (byte) 1;
            List d5 = x.d(stackTraceElementArr, 4);
            if (d5 != null) {
                if (b11 == 1) {
                    arrayList.add(new af.r(name, 4, d5));
                    if (z10) {
                        Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry<Thread, StackTraceElement[]> next = it2.next();
                            Thread key = next.getKey();
                            if (!key.equals(thread)) {
                                StackTraceElement[] k10 = bVar.k(next.getValue());
                                String name2 = key.getName();
                                if (name2 != null) {
                                    it = it2;
                                    List d10 = x.d(k10, 0);
                                    if (d10 != null) {
                                        if (b11 == 1) {
                                            bVar2 = bVar;
                                            arrayList.add(new af.r(name2, 0, d10));
                                        } else {
                                            StringBuilder sb2 = new StringBuilder();
                                            if ((b11 & 1) == 0) {
                                                sb2.append(" importance");
                                            }
                                            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
                                        }
                                    } else {
                                        throw new NullPointerException("Null frames");
                                    }
                                } else {
                                    throw new NullPointerException("Null name");
                                }
                            } else {
                                it = it2;
                                bVar2 = bVar;
                            }
                            it2 = it;
                            bVar = bVar2;
                        }
                    }
                    List unmodifiableList = Collections.unmodifiableList(arrayList);
                    af.p c11 = x.c(cVar, 0);
                    if (b11 == 1) {
                        af.q qVar = new af.q("0", "0", 0L);
                        List<f0.e.d.a.b.AbstractC0006a> a10 = xVar.a();
                        if (a10 != null) {
                            af.n nVar = new af.n(unmodifiableList, c11, null, qVar, a10);
                            if (b10 == 1) {
                                aVar.f741c = new af.m(nVar, null, null, bool, c10, b9, i10);
                                aVar.f742d = xVar.b(i10);
                                af.l a11 = aVar.a();
                                ze.e eVar = this.f35590d;
                                ze.l lVar = this.f35591e;
                                final f0.e.d b12 = b(a(a11, eVar, lVar), lVar);
                                if (!z10) {
                                    this.f35593g.f37514b.a(new Runnable() { // from class: xe.h0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            i0 i0Var = i0.this;
                                            i0Var.getClass();
                                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                                Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                                            }
                                            i0Var.f35588b.c(b12, str, equals);
                                        }
                                    });
                                    return;
                                } else {
                                    this.f35588b.c(b12, str, equals);
                                    return;
                                }
                            }
                            StringBuilder sb3 = new StringBuilder();
                            if ((b10 & 1) == 0) {
                                sb3.append(" uiOrientation");
                            }
                            throw new IllegalStateException(a0.f.j("Missing required properties:", sb3));
                        }
                        throw new NullPointerException("Null binaries");
                    }
                    StringBuilder sb4 = new StringBuilder();
                    if ((b11 & 1) == 0) {
                        sb4.append(" address");
                    }
                    throw new IllegalStateException(a0.f.j("Missing required properties:", sb4));
                }
                StringBuilder sb5 = new StringBuilder();
                if ((b11 & 1) == 0) {
                    sb5.append(" importance");
                }
                throw new IllegalStateException(a0.f.j("Missing required properties:", sb5));
            }
            throw new NullPointerException("Null frames");
        }
        throw new NullPointerException("Null name");
    }

    public final Task f(String str, @NonNull ye.b bVar) {
        boolean z10;
        TaskCompletionSource<y> taskCompletionSource;
        ArrayList b9 = this.f35588b.b();
        ArrayList arrayList = new ArrayList();
        Iterator it = b9.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                bf.a aVar = df.b.f11942g;
                String d5 = df.b.d(file);
                aVar.getClass();
                arrayList.add(new b(bf.a.i(d5), file.getName(), file));
            } catch (IOException e10) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e10);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            y yVar = (y) it2.next();
            if (str == null || str.equals(yVar.c())) {
                ef.a aVar2 = this.f35589c;
                boolean z11 = true;
                if (yVar.a().f() == null || yVar.a().e() == null) {
                    e0 b10 = this.f35592f.b(true);
                    b.a m4 = yVar.a().m();
                    m4.f631e = b10.f35565a;
                    b.a aVar3 = new b.a(m4.a());
                    aVar3.f632f = b10.f35566b;
                    yVar = new b(aVar3.a(), yVar.c(), yVar.b());
                }
                if (str != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                ef.c cVar = aVar2.f12893a;
                synchronized (cVar.f12903f) {
                    taskCompletionSource = new TaskCompletionSource<>();
                    if (z10) {
                        ((AtomicInteger) cVar.f12905i.f22141b).getAndIncrement();
                        if (cVar.f12903f.size() >= cVar.f12902e) {
                            z11 = false;
                        }
                        if (z11) {
                            nd.d dVar = nd.d.f24381w;
                            dVar.c("Enqueueing report: " + yVar.c());
                            dVar.c("Queue size: " + cVar.f12903f.size());
                            cVar.f12904g.execute(new c.a(yVar, taskCompletionSource));
                            dVar.c("Closing task for report: " + yVar.c());
                            taskCompletionSource.trySetResult(yVar);
                        } else {
                            cVar.a();
                            String str2 = "Dropping report due to queue being full: " + yVar.c();
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str2, null);
                            }
                            ((AtomicInteger) cVar.f12905i.f22142c).getAndIncrement();
                            taskCompletionSource.trySetResult(yVar);
                        }
                    } else {
                        cVar.b(yVar, taskCompletionSource);
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(bVar, new a1.b(this, 6)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
