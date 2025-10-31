package gm;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import zr.b0;
import zr.z;

/* compiled from: ReviewUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f14923a;

    public g(f fVar) {
        this.f14923a = fVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Collection collection;
        hm.b it = (hm.b) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        hm.b bVar = this.f14923a.f14920j;
        Intrinsics.checkNotNullParameter(it, "new");
        if (bVar == null || (collection = bVar.f15992a) == null) {
            collection = b0.f39229a;
        }
        ArrayList reviewItems = z.D(it.f15992a, collection);
        Intrinsics.checkNotNullParameter(reviewItems, "reviewItems");
        return new hm.b(reviewItems, it.f15993b, it.f15994c);
    }
}
