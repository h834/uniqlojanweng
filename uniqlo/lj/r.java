package lj;

import com.google.android.material.snackbar.Snackbar;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FragmentExt.kt */
/* loaded from: classes2.dex */
public final class r extends Snackbar.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f22534a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.k f22535b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0<Unit> f22536c;

    public r(h0 h0Var, androidx.lifecycle.t tVar, Function0 function0) {
        this.f22534a = h0Var;
        this.f22535b = tVar;
        this.f22536c = function0;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar.d
    public final void a(int i10, Object obj) {
        h0 h0Var = this.f22534a;
        h0Var.getClass();
        androidx.lifecycle.k lifecycle = this.f22535b;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        lifecycle.c(h0Var);
        h0Var.f22520c.d();
        if (i10 != 4) {
            this.f22536c.invoke();
        }
    }
}
