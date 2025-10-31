package lj;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LifecycleExt.kt */
/* loaded from: classes2.dex */
public final class e0 implements androidx.lifecycle.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1<androidx.lifecycle.r, Unit> f22513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.k f22514b;

    public e0(androidx.lifecycle.t tVar, Function1 function1) {
        this.f22513a = function1;
        this.f22514b = tVar;
    }

    @Override // androidx.lifecycle.d
    public final void b(@NotNull androidx.lifecycle.r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f22513a.invoke(owner);
        this.f22514b.c(this);
    }
}
