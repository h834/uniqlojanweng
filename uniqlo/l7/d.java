package l7;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class d<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f22238a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p<Object, Object> f22239b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f22240c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f22241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f22242e;

    public d(boolean z10, p<Object, Object> pVar, boolean z11, boolean z12, boolean z13) {
        this.f22238a = z10;
        this.f22239b = pVar;
        this.f22240c = z11;
        this.f22241d = z12;
        this.f22242e = z13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair cachedLinkage = (Pair) obj;
        Intrinsics.checkNotNullParameter(cachedLinkage, "cachedLinkage");
        boolean z10 = this.f22238a;
        boolean z11 = this.f22241d;
        boolean z12 = this.f22240c;
        p<Object, Object> pVar = this.f22239b;
        if (z10) {
            return p.e(pVar, z12, z11);
        }
        if (((Boolean) cachedLinkage.f21784a).booleanValue() && !this.f22242e) {
            return new dr.h(new c(0, pVar, cachedLinkage));
        }
        return p.e(pVar, z12, z11);
    }
}
