package p9;

import kotlin.jvm.internal.Intrinsics;
import o9.r;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardSettingFragment.kt */
/* loaded from: classes.dex */
public final class p0 implements r.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f27310a;

    public p0(q0 q0Var) {
        this.f27310a = q0Var;
    }

    @Override // o9.r.a
    public final void a(@NotNull CharSequence errString) {
        Intrinsics.checkNotNullParameter(errString, "errString");
        vt.a.f33658a.a("CardSettingFragment\u3000onAuthenticationError", new Object[0]);
        q0 q0Var = this.f27310a;
        t0 t0Var = q0Var.f27313h0;
        if (t0Var != null) {
            t0Var.x(true);
            q0Var.f0().runOnUiThread(new androidx.activity.l(q0Var, 13));
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // o9.r.a
    public final void b() {
        vt.a.f33658a.a("CardSettingFragment onAuthenticationFailed", new Object[0]);
        q0 q0Var = this.f27310a;
        t0 t0Var = q0Var.f27313h0;
        if (t0Var != null) {
            t0Var.x(true);
            q0Var.f0().runOnUiThread(new androidx.appcompat.widget.d1(q0Var, 14));
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // o9.r.a
    public final void c(@NotNull r.r result) {
        Intrinsics.checkNotNullParameter(result, "result");
        vt.a.f33658a.a("CardSettingFragment onAuthenticationSucceeded", new Object[0]);
        q0 q0Var = this.f27310a;
        t0 t0Var = q0Var.f27313h0;
        if (t0Var != null) {
            t0Var.f27346w.s(true);
            t0 t0Var2 = q0Var.f27313h0;
            if (t0Var2 != null) {
                t0Var2.x(false);
                return;
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
