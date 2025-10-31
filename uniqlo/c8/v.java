package c8;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class v extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object> f7291a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<d0> f7292b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(t<Object, Object> tVar, List<d0> list) {
        super(0);
        this.f7291a = tVar;
        this.f7292b = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f7291a.a(false, this.f7292b);
    }
}
