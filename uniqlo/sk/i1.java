package sk;

import kotlin.jvm.functions.Function0;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i1 extends ms.j implements Function0<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j1 f30965a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var) {
        super(0);
        this.f30965a = j1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z10;
        if (this.f30965a.f30976c.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
