package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import androidx.lifecycle.d0;
import androidx.lifecycle.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProcessLifecycleOwner.kt */
/* loaded from: classes.dex */
public final class a0 implements r {

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public static final a0 f3683q = new a0();

    /* renamed from: a, reason: collision with root package name */
    public int f3684a;

    /* renamed from: b, reason: collision with root package name */
    public int f3685b;

    /* renamed from: e, reason: collision with root package name */
    public Handler f3688e;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3686c = true;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3687d = true;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final t f3689f = new t(this);

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final androidx.activity.l f3690i = new androidx.activity.l(this, 2);

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final b f3691p = new b();

    /* compiled from: ProcessLifecycleOwner.kt */
    /* loaded from: classes.dex */
    public static final class a {
        public static final void a(@NotNull Activity activity, @NotNull Application.ActivityLifecycleCallbacks callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    public final void a() {
        int i10 = this.f3685b + 1;
        this.f3685b = i10;
        if (i10 == 1) {
            if (this.f3686c) {
                this.f3689f.f(k.a.ON_RESUME);
                this.f3686c = false;
            } else {
                Handler handler = this.f3688e;
                Intrinsics.c(handler);
                handler.removeCallbacks(this.f3690i);
            }
        }
    }

    @Override // androidx.lifecycle.r
    @NotNull
    public final k getLifecycle() {
        return this.f3689f;
    }

    /* compiled from: ProcessLifecycleOwner.kt */
    /* loaded from: classes.dex */
    public static final class b implements d0.a {
        public b() {
        }

        @Override // androidx.lifecycle.d0.a
        public final void a() {
            a0 a0Var = a0.this;
            int i10 = a0Var.f3684a + 1;
            a0Var.f3684a = i10;
            if (i10 == 1 && a0Var.f3687d) {
                a0Var.f3689f.f(k.a.ON_START);
                a0Var.f3687d = false;
            }
        }

        @Override // androidx.lifecycle.d0.a
        public final void c() {
            a0.this.a();
        }

        @Override // androidx.lifecycle.d0.a
        public final void b() {
        }
    }
}
