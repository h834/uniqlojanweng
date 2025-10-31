package com.fastretailing.data.search.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: SearchStoreResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchStoreResult {

    @b("items")
    private final List<SearchStoreItem> items;

    @b("pagination")
    private final z pagination;

    @b("total")
    private final int total;

    public SearchStoreResult(int i10, z zVar, List<SearchStoreItem> list) {
        this.total = i10;
        this.pagination = zVar;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchStoreResult copy$default(SearchStoreResult searchStoreResult, int i10, z zVar, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = searchStoreResult.total;
        }
        if ((i11 & 2) != 0) {
            zVar = searchStoreResult.pagination;
        }
        if ((i11 & 4) != 0) {
            list = searchStoreResult.items;
        }
        return searchStoreResult.copy(i10, zVar, list);
    }

    public final int component1() {
        return this.total;
    }

    public final z component2() {
        return this.pagination;
    }

    public final List<SearchStoreItem> component3() {
        return this.items;
    }

    @NotNull
    public final SearchStoreResult copy(int i10, z zVar, List<SearchStoreItem> list) {
        return new SearchStoreResult(i10, zVar, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchStoreResult)) {
            return false;
        }
        SearchStoreResult searchStoreResult = (SearchStoreResult) obj;
        if (this.total == searchStoreResult.total && Intrinsics.a(this.pagination, searchStoreResult.pagination) && Intrinsics.a(this.items, searchStoreResult.items)) {
            return true;
        }
        return false;
    }

    public final List<SearchStoreItem> getItems() {
        return this.items;
    }

    public final z getPagination() {
        return this.pagination;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.total) * 31;
        z zVar = this.pagination;
        int i10 = 0;
        if (zVar == null) {
            hashCode = 0;
        } else {
            hashCode = zVar.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        List<SearchStoreItem> list = this.items;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchStoreResult(total=");
        sb2.append(this.total);
        sb2.append(", pagination=");
        sb2.append(this.pagination);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
