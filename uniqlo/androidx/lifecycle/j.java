package androidx.lifecycle;

import androidx.lifecycle.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacySavedStateHandleController.kt */
/* loaded from: classes.dex */
public final class j implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f3721a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q4.c f3722b;

    public j(k kVar, q4.c cVar) {
        this.f3721a = kVar;
        this.f3722b = cVar;
    }

    @Override // androidx.lifecycle.p
    public final void f(@NotNull r source, @NotNull k.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == k.a.ON_START) {
            this.f3721a.c(this);
            this.f3722b.d();
        }
    }
}
