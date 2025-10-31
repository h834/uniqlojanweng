package io.objectbox.query;

import io.objectbox.f;

/* loaded from: classes2.dex */
public class PropertyQuery {

    /* renamed from: a, reason: collision with root package name */
    public final Query<?> f17404a;

    /* renamed from: b, reason: collision with root package name */
    public final long f17405b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17406c;

    public PropertyQuery(Query<?> query, f<?> fVar) {
        this.f17404a = query;
        this.f17405b = query.f17414p;
        this.f17406c = fVar.f17368b;
    }

    public native String[] nativeFindStrings(long j10, long j11, int i10, boolean z10, boolean z11, boolean z12, String str);
}
