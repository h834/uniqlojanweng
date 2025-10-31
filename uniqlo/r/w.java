package r;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.p0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import r.b;

/* compiled from: BiometricViewModel.java */
/* loaded from: classes.dex */
public final class w extends p0 {
    public androidx.lifecycle.x<d> A;
    public androidx.lifecycle.x<CharSequence> B;
    public androidx.lifecycle.x<Boolean> C;
    public androidx.lifecycle.x<Boolean> D;
    public androidx.lifecycle.x<Boolean> F;
    public androidx.lifecycle.x<Integer> H;
    public androidx.lifecycle.x<CharSequence> I;

    /* renamed from: d, reason: collision with root package name */
    public Executor f28936d;

    /* renamed from: e, reason: collision with root package name */
    public q f28937e;

    /* renamed from: f, reason: collision with root package name */
    public t f28938f;

    /* renamed from: i, reason: collision with root package name */
    public s f28939i;

    /* renamed from: p, reason: collision with root package name */
    public r.b f28940p;

    /* renamed from: q, reason: collision with root package name */
    public x f28941q;

    /* renamed from: r, reason: collision with root package name */
    public c f28942r;

    /* renamed from: s, reason: collision with root package name */
    public CharSequence f28943s;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f28945v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f28946w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f28947x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f28948y;

    /* renamed from: z, reason: collision with root package name */
    public androidx.lifecycle.x<r> f28949z;

    /* renamed from: t, reason: collision with root package name */
    public int f28944t = 0;
    public boolean E = true;
    public int G = 0;

    /* compiled from: BiometricViewModel.java */
    /* loaded from: classes.dex */
    public static final class a extends b.c {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<w> f28950a;

        public a(w wVar) {
            this.f28950a = new WeakReference<>(wVar);
        }

        @Override // r.b.c
        public final void a(int i10, CharSequence charSequence) {
            WeakReference<w> weakReference = this.f28950a;
            if (weakReference.get() != null && !weakReference.get().f28946w && weakReference.get().f28945v) {
                weakReference.get().u(new d(i10, charSequence));
            }
        }

        @Override // r.b.c
        public final void b() {
            WeakReference<w> weakReference = this.f28950a;
            if (weakReference.get() != null && weakReference.get().f28945v) {
                w wVar = weakReference.get();
                if (wVar.C == null) {
                    wVar.C = new androidx.lifecycle.x<>();
                }
                w.y(wVar.C, Boolean.TRUE);
            }
        }

        @Override // r.b.c
        public final void c(@NonNull r rVar) {
            boolean z10;
            WeakReference<w> weakReference = this.f28950a;
            if (weakReference.get() != null && weakReference.get().f28945v) {
                int i10 = -1;
                if (rVar.f28926b == -1) {
                    int s10 = weakReference.get().s();
                    if ((s10 & 32767) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && !r.c.a(s10)) {
                        i10 = 2;
                    }
                    rVar = new r(rVar.f28925a, i10);
                }
                w wVar = weakReference.get();
                if (wVar.f28949z == null) {
                    wVar.f28949z = new androidx.lifecycle.x<>();
                }
                w.y(wVar.f28949z, rVar);
            }
        }
    }

    /* compiled from: BiometricViewModel.java */
    /* loaded from: classes.dex */
    public static class b implements Executor {

        /* renamed from: a, reason: collision with root package name */
        public final Handler f28951a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f28951a.post(runnable);
        }
    }

    /* compiled from: BiometricViewModel.java */
    /* loaded from: classes.dex */
    public static class c implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<w> f28952a;

        public c(w wVar) {
            this.f28952a = new WeakReference<>(wVar);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            WeakReference<w> weakReference = this.f28952a;
            if (weakReference.get() != null) {
                weakReference.get().x(true);
            }
        }
    }

    public static <T> void y(androidx.lifecycle.x<T> xVar, T t7) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            xVar.h(t7);
        } else {
            xVar.i(t7);
        }
    }

    public final int s() {
        int i10;
        t tVar = this.f28938f;
        if (tVar != null) {
            if (this.f28939i != null) {
                i10 = 15;
            } else {
                i10 = 255;
            }
            if (tVar.f28934d) {
                return i10 | 32768;
            }
            return i10;
        }
        return 0;
    }

    public final CharSequence t() {
        CharSequence charSequence = this.f28943s;
        if (charSequence != null) {
            return charSequence;
        }
        t tVar = this.f28938f;
        if (tVar != null) {
            tVar.getClass();
            return "";
        }
        return null;
    }

    public final void u(d dVar) {
        if (this.A == null) {
            this.A = new androidx.lifecycle.x<>();
        }
        y(this.A, dVar);
    }

    public final void v(@NonNull CharSequence charSequence) {
        if (this.I == null) {
            this.I = new androidx.lifecycle.x<>();
        }
        y(this.I, charSequence);
    }

    public final void w(int i10) {
        if (this.H == null) {
            this.H = new androidx.lifecycle.x<>();
        }
        y(this.H, Integer.valueOf(i10));
    }

    public final void x(boolean z10) {
        if (this.D == null) {
            this.D = new androidx.lifecycle.x<>();
        }
        y(this.D, Boolean.valueOf(z10));
    }
}
