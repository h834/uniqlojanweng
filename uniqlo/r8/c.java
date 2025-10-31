package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import io.objectbox.query.Query;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29150a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29151b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f29150a = i10;
        this.f29151b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String a10;
        switch (this.f29150a) {
            case 0:
                n this$0 = (n) this.f29151b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.f29294g.a(this$0.f29301o.readTaxonomyTree());
            case 1:
                k9.b bVar = (k9.b) ((SPAResponseT) this.f29151b).getResult();
                if (bVar == null || (a10 = bVar.a()) == null) {
                    return "";
                }
                return a10;
            case 2:
                return ((ag.e) this.f29151b).f869d;
            default:
                Query query = (Query) this.f29151b;
                List nativeFind = query.nativeFind(query.f17414p, query.f17407a.c().internalHandle(), 0L, 0L);
                if (query.f17411e != null) {
                    Iterator it = nativeFind.iterator();
                    while (it.hasNext()) {
                        if (!query.f17411e.a(it.next())) {
                            it.remove();
                        }
                    }
                }
                List<wp.a<T, ?>> list = query.f17410d;
                if (list != 0) {
                    Iterator it2 = nativeFind.iterator();
                    while (it2.hasNext()) {
                        it2.next();
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            ((wp.a) it3.next()).getClass();
                            if (query.f17410d != null) {
                                throw null;
                            }
                        }
                    }
                }
                Comparator<T> comparator = query.f17412f;
                if (comparator != 0) {
                    Collections.sort(nativeFind, comparator);
                }
                return nativeFind;
        }
    }
}
