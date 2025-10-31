package gl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemberViewModel.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<String, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f14901a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f14902b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, j jVar) {
        super(1);
        this.f14901a = str;
        this.f14902b = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        String oldTickerString = str;
        Intrinsics.checkNotNullParameter(oldTickerString, "oldTickerString");
        boolean a10 = Intrinsics.a(this.f14901a, oldTickerString);
        j jVar = this.f14902b;
        if (!a10) {
            jVar.H.s(Boolean.TRUE);
        } else {
            jVar.H.s(Boolean.FALSE);
        }
        return Unit.f21786a;
    }
}
