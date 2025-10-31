package r8;

import kotlin.jvm.functions.Function0;
import r8.a;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class y extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29474a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29475b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar, String str) {
        super(0);
        this.f29474a = tVar;
        this.f29475b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return a.C0406a.a(this.f29474a, this.f29475b, null, 4);
    }
}
