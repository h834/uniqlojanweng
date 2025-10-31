package h8;

import a1.g;
import android.content.Context;
import hr.h;
import hr.m;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vb.e;
import wq.j;

/* compiled from: LocationDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d implements a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f15624a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k7.a f15625b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public m f15626c;

    /* renamed from: d, reason: collision with root package name */
    public e f15627d;

    /* renamed from: e, reason: collision with root package name */
    public b f15628e;

    /* renamed from: f, reason: collision with root package name */
    public long f15629f;

    /* renamed from: g, reason: collision with root package name */
    public Pair<Double, Double> f15630g;

    public d(@NotNull Context context, @NotNull k7.a dataErrorObserver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataErrorObserver, "dataErrorObserver");
        this.f15624a = context;
        this.f15625b = dataErrorObserver;
        m mVar = new m(new h(new g(this, 4)), ar.a.f6229d, new s7.c(this, 1));
        Intrinsics.checkNotNullExpressionValue(mVar, "doOnDispose(...)");
        this.f15626c = mVar;
    }

    @Override // h8.a
    @NotNull
    public final j<Pair<Double, Double>> a() {
        return this.f15626c;
    }
}
