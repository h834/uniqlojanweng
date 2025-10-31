package h2;

import androidx.media3.common.p;
import com.fastretailing.data.product.entity.local.ProductCache;
import d2.j;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e0 implements j.a, wp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f15242a;

    public /* synthetic */ e0(List list) {
        this.f15242a = list;
    }

    @Override // wp.b
    public final boolean a(Object obj) {
        List l1ids = this.f15242a;
        Intrinsics.checkNotNullParameter(l1ids, "$l1ids");
        return !l1ids.contains(((ProductCache) obj).o());
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        ((p.c) obj).Z(this.f15242a);
    }
}
