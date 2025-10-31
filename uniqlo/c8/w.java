package c8;

import kotlin.jvm.functions.Function0;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class w extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object> f7293a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7294b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(t<Object, Object> tVar, String str) {
        super(0);
        this.f7293a = tVar;
        this.f7294b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f7293a.c(this.f7294b, false);
    }
}
