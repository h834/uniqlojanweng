package c8;

import c8.i;
import kotlin.jvm.functions.Function0;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class c0 extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object> f7226a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7227b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7228c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f7229d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(t<Object, Object> tVar, int i10, int i11, String str) {
        super(0);
        this.f7226a = tVar;
        this.f7227b = i10;
        this.f7228c = i11;
        this.f7229d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return i.a.a(this.f7226a, this.f7227b, this.f7228c, false, this.f7229d, 8);
    }
}
