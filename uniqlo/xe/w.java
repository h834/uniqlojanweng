package xe;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: CrashlyticsCore.java */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final Context f35639a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f35640b;

    /* renamed from: c, reason: collision with root package name */
    public final l2.o f35641c;

    /* renamed from: d, reason: collision with root package name */
    public final long f35642d;

    /* renamed from: e, reason: collision with root package name */
    public h2.j0 f35643e;

    /* renamed from: f, reason: collision with root package name */
    public h2.j0 f35644f;

    /* renamed from: g, reason: collision with root package name */
    public q f35645g;
    public final f0 h;

    /* renamed from: i, reason: collision with root package name */
    public final df.d f35646i;

    /* renamed from: j, reason: collision with root package name */
    public final we.b f35647j;

    /* renamed from: k, reason: collision with root package name */
    public final ve.a f35648k;

    /* renamed from: l, reason: collision with root package name */
    public final j f35649l;

    /* renamed from: m, reason: collision with root package name */
    public final ue.a f35650m;

    /* renamed from: n, reason: collision with root package name */
    public final ue.g f35651n;

    /* renamed from: o, reason: collision with root package name */
    public final ye.f f35652o;

    public w(fe.f fVar, f0 f0Var, ue.b bVar, a0 a0Var, a1.d dVar, gl.i iVar, df.d dVar2, j jVar, ue.g gVar, ye.f fVar2) {
        this.f35640b = a0Var;
        fVar.a();
        this.f35639a = fVar.f13782a;
        this.h = f0Var;
        this.f35650m = bVar;
        this.f35647j = dVar;
        this.f35648k = iVar;
        this.f35646i = dVar2;
        this.f35649l = jVar;
        this.f35651n = gVar;
        this.f35652o = fVar2;
        this.f35642d = System.currentTimeMillis();
        this.f35641c = new l2.o(2);
    }

    public final void a(ff.h hVar) {
        ff.f fVar;
        ye.f.a();
        ye.f.a();
        this.f35643e.b();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                this.f35647j.b(new we.a() { // from class: xe.v
                    @Override // we.a
                    public final void a(String str) {
                        w wVar = w.this;
                        wVar.getClass();
                        wVar.f35652o.f37513a.a(new t(wVar, System.currentTimeMillis() - wVar.f35642d, str));
                    }
                });
                this.f35645g.g();
                fVar = (ff.f) hVar;
            } catch (Exception e10) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e10);
            }
            if (fVar.b().f13804b.f13809a) {
                if (!this.f35645g.d(fVar)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                this.f35645g.h(fVar.f13822i.get().getTask());
                c();
                return;
            }
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
            }
            throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
        } catch (Throwable th2) {
            c();
            throw th2;
        }
    }

    public final void b(ff.f fVar) {
        Future<?> submit = this.f35652o.f37513a.f37506a.submit(new s(this, fVar, 0));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            submit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e10);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e11) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e12);
        }
    }

    public final void c() {
        ye.f.a();
        try {
            h2.j0 j0Var = this.f35643e;
            df.d dVar = (df.d) j0Var.f15337c;
            String str = (String) j0Var.f15336b;
            dVar.getClass();
            if (!new File(dVar.f11951c, str).delete()) {
                Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
            }
        } catch (Exception e10) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e10);
        }
    }
}
