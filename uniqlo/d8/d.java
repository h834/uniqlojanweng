package d8;

import com.fastretailing.data.history.entity.SearchHistory;
import com.fastretailing.data.history.entity.SearchType;
import dr.h;
import hr.f0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import z7.t;

/* compiled from: QueryHistoryDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d<T> implements a<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f11795a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x<T, List<SearchHistory>> f11796b;

    public d(@NotNull e local, @NotNull x<T, List<SearchHistory>> mapper) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f11795a = local;
        this.f11796b = mapper;
    }

    @Override // d8.a
    @NotNull
    public final h R(long j10) {
        h hVar = new h(new b(this, 0, j10));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // d8.a
    @NotNull
    public final h u0() {
        h hVar = new h(new l7.b(this, 3));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // d8.a
    @NotNull
    public final h v0(int i10, @NotNull String keyword, @NotNull String url, Integer num, String str, Integer num2, String str2, Integer num3, String str3, int i11, String str4, String str5) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(url, "url");
        int i12 = 2;
        h hVar = new h(new t(i12, this, new SearchHistory(0L, SearchType.Companion.getByValue(i10), keyword, url, System.currentTimeMillis(), num, str, num2, str2, num3, str3, i11, str4, str5, 1, null)));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // d8.a
    @NotNull
    public final f0 w0() {
        hr.h c10 = this.f11795a.c();
        c cVar = new c(this);
        c10.getClass();
        f0 f0Var = new f0(c10, cVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // d8.a
    @NotNull
    public final h x0(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        h hVar = new h(new l7.c(3, query, this));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }
}
