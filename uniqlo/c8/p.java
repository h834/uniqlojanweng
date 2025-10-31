package c8;

import c8.i;
import kotlin.jvm.functions.Function0;

/* compiled from: FavoritesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class p extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<Object, Object> f7263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7264b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7265c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f7266d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(k<Object, Object> kVar, int i10, int i11, String str) {
        super(0);
        this.f7263a = kVar;
        this.f7264b = i10;
        this.f7265c = i11;
        this.f7266d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return i.a.a(this.f7263a, this.f7264b, this.f7265c, false, this.f7266d, 8);
    }
}
