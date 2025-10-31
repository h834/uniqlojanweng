package mk;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: FavoriteListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f23263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f23264b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<gk.k> f23265c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e eVar, boolean z10, List<gk.k> list) {
        super(0);
        this.f23263a = eVar;
        this.f23264b = z10;
        this.f23265c = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f23263a.a5(this.f23265c, this.f23264b);
        return Unit.f21786a;
    }
}
