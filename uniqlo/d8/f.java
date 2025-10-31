package d8;

import com.fastretailing.data.history.entity.SearchHistory;
import com.fastretailing.data.history.entity.SearchHistory_;
import com.fastretailing.data.history.entity.SearchType;
import hr.h;
import io.objectbox.Cursor;
import io.objectbox.query.QueryBuilder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: SearchLocalBox.kt */
/* loaded from: classes.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<SearchHistory> f11797a;

    public f(@NotNull io.objectbox.a<SearchHistory> box) {
        Intrinsics.checkNotNullParameter(box, "box");
        this.f11797a = box;
    }

    @Override // d8.e
    public final void a() {
        this.f11797a.m();
    }

    @Override // d8.e
    public final long b(@NotNull SearchHistory history) {
        SearchHistory searchHistory;
        SearchHistory searchHistory2;
        io.objectbox.a aVar;
        Intrinsics.checkNotNullParameter(history, "history");
        SearchType type = history.getType();
        SearchType searchType = SearchType.KEYWORD;
        io.objectbox.a aVar2 = this.f11797a;
        if (type != searchType && history.getType() != SearchType.FEATURE) {
            if (history.getType() == SearchType.NEWCATEGORY) {
                QueryBuilder i10 = aVar2.i();
                i10.e(SearchHistory_.url, String.valueOf(history.getUrl()), QueryBuilder.b.CASE_INSENSITIVE);
                searchHistory = (SearchHistory) i10.a().d0();
            } else {
                QueryBuilder i11 = aVar2.i();
                io.objectbox.f<SearchHistory> fVar = SearchHistory_.classId;
                Intrinsics.c(history.getClassId());
                i11.d(fVar, r3.intValue());
                if (history.getCategoryId() == null) {
                    i11.i(SearchHistory_.categoryId);
                    searchHistory = (SearchHistory) i11.a().d0();
                } else {
                    i11.d(SearchHistory_.categoryId, history.getCategoryId().intValue());
                    searchHistory = (SearchHistory) i11.a().d0();
                }
            }
        } else {
            QueryBuilder i12 = aVar2.i();
            i12.e(SearchHistory_.keyword, history.getKeyword(), QueryBuilder.b.CASE_INSENSITIVE);
            searchHistory = (SearchHistory) i12.a().d0();
        }
        if (aVar2.d().size() >= 30 && searchHistory == null) {
            ArrayList d5 = aVar2.d();
            Intrinsics.checkNotNullExpressionValue(d5, "getAll(...)");
            Object t7 = z.t(d5);
            Cursor f10 = aVar2.f();
            try {
                f10.deleteEntity(f10.getId(t7));
                aVar2.b(f10);
            } finally {
                aVar2.k(f10);
            }
        }
        if (searchHistory != null) {
            searchHistory2 = SearchHistory.copy$default(history, searchHistory.getId(), null, null, null, 0L, null, null, null, null, null, null, 0, null, null, 16382, null);
            aVar = aVar2;
        } else {
            searchHistory2 = history;
            aVar = aVar2;
        }
        return aVar.g(searchHistory2);
    }

    @Override // d8.e
    @NotNull
    public final h c() {
        QueryBuilder<SearchHistory> i10 = this.f11797a.i();
        i10.m(SearchHistory_.timestamp);
        h a10 = zp.c.a(i10.a());
        Intrinsics.checkNotNullExpressionValue(a10, "observable(...)");
        return a10;
    }

    @Override // d8.e
    public final void d(long j10) {
        io.objectbox.a<SearchHistory> aVar = this.f11797a;
        Cursor<SearchHistory> f10 = aVar.f();
        try {
            f10.deleteEntity(j10);
            aVar.b(f10);
        } finally {
            aVar.k(f10);
        }
    }
}
