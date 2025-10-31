package xl;

import kotlin.jvm.functions.Function0;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class j0 extends ms.j implements Function0<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f35930a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var) {
        super(0);
        this.f35930a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z10;
        if (this.f35930a.f35969d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
