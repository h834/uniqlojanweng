package mk;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: FavoriteListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f23260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f23261b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<gk.k> f23262c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, boolean z10, List<gk.k> list) {
        super(0);
        this.f23260a = eVar;
        this.f23261b = z10;
        this.f23262c = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f23260a.a5(this.f23262c, this.f23261b);
        return Unit.f21786a;
    }
}
