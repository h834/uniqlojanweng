package z8;

import kotlin.jvm.functions.Function0;
import wq.p;

/* compiled from: StoreBasketDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class j extends ms.j implements Function0<p<Object>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<Object, Object, Object, Object> f38164a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38165b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k<Object, Object, Object, Object> kVar, String str) {
        super(0);
        this.f38164a = kVar;
        this.f38165b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final p<Object> invoke() {
        return this.f38164a.a(this.f38165b);
    }
}
