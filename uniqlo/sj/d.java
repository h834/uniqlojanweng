package sj;

import an.o1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountSettingViewModel.kt */
/* loaded from: classes2.dex */
public final class d<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f30845a;

    public d(f fVar) {
        this.f30845a = fVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        tj.a it = (tj.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z10 = it.f31711c;
        f fVar = this.f30845a;
        fVar.f30853v.s(z10);
        if (z10) {
            fVar.f30854w.s(it.f31710b);
            if (fVar.G) {
                fVar.f30857z.c(o1.f1589a);
            }
        } else {
            if (fVar.H) {
                fVar.A.c(o1.f1589a);
            }
            if (fVar.F) {
                fVar.f30855x.c(o1.f1589a);
            }
        }
        fVar.F = false;
        fVar.G = false;
    }
}
