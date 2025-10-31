package v8;

import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class u<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object, Object, Object, Object> f33187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33188b;

    public u(l<Object, Object, Object, Object> lVar, String str) {
        this.f33187a = lVar;
        this.f33188b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        l<Object, Object, Object, Object> lVar = this.f33187a;
        lVar.f33146y.b(lVar.f33134l.a(new SPAResponseT<>("", null)), this.f33188b);
    }
}
