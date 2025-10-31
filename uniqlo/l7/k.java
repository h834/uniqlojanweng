package l7;

import io.objectbox.query.Query;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22284b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f22283a = i10;
        this.f22284b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z10;
        switch (this.f22283a) {
            case 0:
                st.d it = (st.d) this.f22284b;
                Intrinsics.checkNotNullParameter(it, "$it");
                return it;
            case 1:
                a8.i this$0 = (a8.i) this.f22284b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                String a10 = this$0.f409d.a();
                boolean z11 = true;
                if (a10.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 || Intrinsics.a(a10, this$0.f408c.u())) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            default:
                Query query = (Query) this.f22284b;
                Object nativeFindFirst = query.nativeFindFirst(query.f17414p, query.f17407a.c().internalHandle());
                List<wp.a<T, ?>> list = query.f17410d;
                if (list != 0 && nativeFindFirst != null) {
                    Iterator it2 = list.iterator();
                    if (it2.hasNext()) {
                        ((wp.a) it2.next()).getClass();
                        throw null;
                    }
                }
                return nativeFindFirst;
        }
    }
}
