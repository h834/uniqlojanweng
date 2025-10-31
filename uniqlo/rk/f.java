package rk;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: FlexibleUpdateUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29756a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f29757b;

    public f(int i10, g gVar) {
        this.f29756a = i10;
        this.f29757b = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        zm.a aVar = (zm.a) lVar.f37747a;
        Long l10 = (Long) lVar.f37748b;
        q8.x0 x0Var = (q8.x0) lVar.f37749c;
        boolean z11 = false;
        if (this.f29756a >= aVar.f39060l) {
            Intrinsics.c(l10);
            long longValue = l10.longValue();
            this.f29757b.getClass();
            if (System.currentTimeMillis() - longValue >= 604800000) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && x0Var == q8.x0.NORMAL) {
                z11 = true;
            }
        }
        return Boolean.valueOf(z11);
    }
}
