package androidx.activity;

import androidx.activity.k;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FullyDrawnReporter.kt */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Function0<Unit> f2050a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f2051b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2052c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f2053d;

    public o(@NotNull k.i executor, @NotNull f reportFullyDrawn) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.f2050a = reportFullyDrawn;
        this.f2051b = new Object();
        this.f2053d = new ArrayList();
    }
}
