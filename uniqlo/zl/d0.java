package zl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCategoryTabViewModel.kt */
/* loaded from: classes2.dex */
public final class d0 extends androidx.lifecycle.p0 implements l3 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.a<g3> f38553d;

    public d0() {
        tr.a<g3> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38553d = D;
    }

    @Override // zl.l3
    @NotNull
    public final tr.a<g3> i() {
        return this.f38553d;
    }

    @Override // zl.l3
    public final void j(g3 g3Var, z1 z1Var, x xVar, y8.c cVar, Context context) {
        if (g3Var != null) {
            this.f38553d.c(g3Var);
            return;
        }
        throw new IllegalArgumentException("In ProductCategoryTabViewModel, tabList must not be null");
    }
}
