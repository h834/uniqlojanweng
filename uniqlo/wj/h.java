package wj;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeReaderUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f34329a;

    public h(g gVar) {
        this.f34329a = gVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<xj.a> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f34329a.f34317l.c(it);
    }
}
