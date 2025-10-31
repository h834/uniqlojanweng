package pk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import vt.a;
import xl.y;

/* compiled from: FavoriteSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f27577a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27578b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(k kVar, String str) {
        super(0);
        this.f27577a = kVar;
        this.f27578b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        String str;
        a.C0488a c0488a = vt.a.f33658a;
        y yVar = this.f27577a.f27572w;
        if (yVar != null) {
            str = yVar.f36174b;
        } else {
            str = null;
        }
        StringBuilder o10 = a0.f.o("Product removed from favorites for L1ID ", str, " and L2ID ");
        o10.append(this.f27578b);
        c0488a.a(o10.toString(), new Object[0]);
        return Unit.f21786a;
    }
}
