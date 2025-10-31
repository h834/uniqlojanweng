package sk;

import kotlin.jvm.functions.Function0;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f2 extends ms.j implements Function0<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f30930a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(h2 h2Var) {
        super(0);
        this.f30930a = h2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z10;
        if (this.f30930a.f30950a.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
