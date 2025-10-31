package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.a.d;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class a<O extends a.d> {

    /* renamed from: a, reason: collision with root package name */
    public final int f8503a;

    /* renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.common.api.a f8504b;

    /* renamed from: c, reason: collision with root package name */
    public final a.d f8505c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8506d;

    public a(com.google.android.gms.common.api.a aVar, a.d dVar, String str) {
        this.f8504b = aVar;
        this.f8505c = dVar;
        this.f8506d = str;
        this.f8503a = Arrays.hashCode(new Object[]{aVar, dVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!com.google.android.gms.common.internal.p.a(this.f8504b, aVar.f8504b) || !com.google.android.gms.common.internal.p.a(this.f8505c, aVar.f8505c) || !com.google.android.gms.common.internal.p.a(this.f8506d, aVar.f8506d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f8503a;
    }
}
