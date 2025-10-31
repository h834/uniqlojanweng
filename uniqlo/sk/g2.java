package sk;

import kotlin.jvm.functions.Function0;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g2 extends ms.j implements Function0<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f30942a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var) {
        super(0);
        this.f30942a = h2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z10;
        if (this.f30942a.f30951b.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
