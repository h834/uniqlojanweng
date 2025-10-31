package com.fastretailing.data.search.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchStores.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchStores {

    @b("result")
    private final SearchStoreResult result;

    @b("status")
    private final String status;

    public SearchStores(String str, SearchStoreResult searchStoreResult) {
        this.status = str;
        this.result = searchStoreResult;
    }

    public static /* synthetic */ SearchStores copy$default(SearchStores searchStores, String str, SearchStoreResult searchStoreResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = searchStores.status;
        }
        if ((i10 & 2) != 0) {
            searchStoreResult = searchStores.result;
        }
        return searchStores.copy(str, searchStoreResult);
    }

    public final String component1() {
        return this.status;
    }

    public final SearchStoreResult component2() {
        return this.result;
    }

    @NotNull
    public final SearchStores copy(String str, SearchStoreResult searchStoreResult) {
        return new SearchStores(str, searchStoreResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchStores)) {
            return false;
        }
        SearchStores searchStores = (SearchStores) obj;
        if (Intrinsics.a(this.status, searchStores.status) && Intrinsics.a(this.result, searchStores.result)) {
            return true;
        }
        return false;
    }

    public final SearchStoreResult getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        SearchStoreResult searchStoreResult = this.result;
        if (searchStoreResult != null) {
            i10 = searchStoreResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "SearchStores(status=" + this.status + ", result=" + this.result + ')';
    }
}
