package vm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StyleHintListViewModel.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function1<wm.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f33527a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33528b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, String str) {
        super(1);
        this.f33527a = iVar;
        this.f33528b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(wm.e eVar) {
        wm.e it = eVar;
        Intrinsics.checkNotNullParameter(it, "it");
        wm.e b9 = wm.e.b(it, null, 3);
        i iVar = this.f33527a;
        iVar.f33532s = b9;
        iVar.f33529p.Z2(this.f33528b, b9.f34814b, false);
        return Unit.f21786a;
    }
}
