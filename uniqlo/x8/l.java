package x8;

import aj.t;
import android.util.Log;
import com.fastretailing.data.search.entity.SearchStoreItem;
import com.fastretailing.data.store.entity.Store;
import com.fastretailing.data.store.entity.local.StoreCache;
import hr.f0;
import hr.s;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: StoreLocalBox.kt */
/* loaded from: classes.dex */
public final class l implements j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<StoreCache> f35199a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.d<Store> f35200b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.d<SearchStoreItem> f35201c;

    public l(@NotNull io.objectbox.a box, @NotNull w7.e detailAdapter, @NotNull w7.e searchAdapter) {
        Intrinsics.checkNotNullParameter(box, "box");
        Intrinsics.checkNotNullParameter(detailAdapter, "detailAdapter");
        Intrinsics.checkNotNullParameter(searchAdapter, "searchAdapter");
        this.f35199a = box;
        this.f35200b = detailAdapter;
        this.f35201c = searchAdapter;
    }

    @Override // x8.j
    public final void a() {
        this.f35199a.m();
    }

    @Override // x8.j
    @NotNull
    public final f0 b(long j10) {
        io.objectbox.f<StoreCache> id2 = com.fastretailing.data.store.entity.local.a.f8167d;
        Intrinsics.checkNotNullExpressionValue(id2, "id");
        QueryBuilder<StoreCache> i10 = this.f35199a.i();
        i10.d(id2, j10);
        s sVar = new s(zp.c.a(i10.a()), b8.a.f6662a);
        Intrinsics.checkNotNullExpressionValue(sVar, "filter(...)");
        f0 f0Var = new f0(sVar, t.f1116b);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        f0 f0Var2 = new f0(f0Var.j(), new k(j10, this));
        Intrinsics.checkNotNullExpressionValue(f0Var2, "map(...)");
        return f0Var2;
    }

    @Override // x8.j
    public final void c(@NotNull List<SearchStoreItem> stores) {
        boolean z10;
        Intrinsics.checkNotNullParameter(stores, "stores");
        for (SearchStoreItem searchStoreItem : stores) {
            String g1ImsStoreId6 = searchStoreItem.getG1ImsStoreId6();
            if (g1ImsStoreId6 != null && g1ImsStoreId6.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                long j10 = 0;
                try {
                    h.a aVar = yr.h.f37737b;
                    j10 = Long.parseLong(searchStoreItem.getG1ImsStoreId6());
                    Unit unit = Unit.f21786a;
                } catch (Throwable th2) {
                    h.a aVar2 = yr.h.f37737b;
                    yr.i.a(th2);
                }
                this.f35199a.g(new StoreCache(j10, this.f35201c.b(searchStoreItem)));
            }
        }
    }

    @Override // x8.j
    public final long d(@NotNull Store store) {
        boolean z10;
        Intrinsics.checkNotNullParameter(store, "store");
        String g1ImsStoreId6 = store.getG1ImsStoreId6();
        if (g1ImsStoreId6 != null && g1ImsStoreId6.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        long j10 = 0;
        if (z10) {
            return 0L;
        }
        try {
            h.a aVar = yr.h.f37737b;
            j10 = Long.parseLong(store.getG1ImsStoreId6());
            Unit unit = Unit.f21786a;
        } catch (Throwable th2) {
            h.a aVar2 = yr.h.f37737b;
            yr.i.a(th2);
        }
        StoreCache storeCache = new StoreCache(j10, this.f35200b.b(store));
        io.objectbox.a<StoreCache> aVar3 = this.f35199a;
        long g4 = aVar3.g(storeCache);
        StringBuilder sb2 = new StringBuilder("putStore ");
        sb2.append(store.getStoreId());
        sb2.append(": ");
        List<StoreCache> M = aVar3.i().a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        List<StoreCache> list = M;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((StoreCache) it.next()).a());
        }
        sb2.append(arrayList);
        Log.d("StoreLocalBox", sb2.toString());
        return g4;
    }
}
