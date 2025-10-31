package pm;

import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d0 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StoreListUseCaseImpl f27606a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27607b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f27608c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(StoreListUseCaseImpl storeListUseCaseImpl, String str, int i10, String str2) {
        super(0);
        this.f27606a = storeListUseCaseImpl;
        this.f27607b = str;
        this.f27608c = i10;
        this.f27609d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f27606a.E4(this.f27608c, this.f27607b, this.f27609d);
        return Unit.f21786a;
    }
}
